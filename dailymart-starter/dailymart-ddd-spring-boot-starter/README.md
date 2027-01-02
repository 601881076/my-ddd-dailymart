# DailyMart 如何用工作单元替代 ThreadLocal 追踪聚合

给用户 31 赠送 100 积分，第一次查询时积分是 0。调用 `addPoints` 后，在同一次业务操作里再查一次，应该看到多少？什么时候执行数据库更新？

在当前 DDD 框架中，**把同一个 `UnitOfWork` 传给同一个仓储**，第二次查询会拿到第一次返回的对象，能看到 100 积分。此时还没有执行更新。调用 `work.commit()` 后，框架才比较快照并调用仓储写库。数据库事务仍由应用层管理。

旧版 `c9ce8bf` 用线程保存快照，`854b046` 引入了显式工作单元。现在普通仓储与追踪仓储各自独立。**用户注册和赠积分仍使用普通仓储，购物车仓储已采用追踪接口。**

## 1. 先看项目实际运行的注册流程

| 时机 | 代码入口 | 发生了什么 |
| --- | --- | --- |
| 收到注册请求 | [CustomerController.register][controller] | `POST /api/customer/register` 调用应用服务 |
| 进入 Spring 事务 | [CustomerUserService.register][service] | 查重、构建用户，调用 `customerUserRepository.save(customerUser)` |
| 第一次写库 | [CustomerUserRepositoryImpl.save][impl] | 新用户没有 ID，执行 `insert`，把数据库生成的 ID 回填到聚合 |
| 发布注册事件 | [CustomerUserService.register][service] | 将已回填 ID 的用户放入 `UserRegisteredEvent`，发布事件并组装返回 DTO |
| 事务提交前 | [UserRegistrationListener.handlerUserRegisteredEvent][listener] | `BEFORE_COMMIT` 监听器从事件中取出同一用户，调用 [addPoints(100, …)][customer]，再调用 `save` |
| 第二次写库 | [CustomerUserRepositoryImpl.save][impl] | 用户已有正数 ID，执行 `updateById`。随后由 Spring 完成事务提交 |

[CustomerUserRepository][users] 继承的是 [Repository][repo]，其实现自己判断插入或更新。监听器拿到同一对象，是因为事件携带了该对象。这里没有调用 `UnitOfWork`，旧版用户仓储也没有继承下面的追踪模板。

## 2. 旧版把快照放在哪里

旧版 `AggregateRepositorySupport` 在构造时通过 `AggregateManagerFactory` 创建 `ThreadLocalAggregateManager`。每个管理器用 `ThreadLocal.withInitial` 为当前线程创建一个 `DbContext`，其中的 `Map<ID, T>` 保存聚合的深拷贝。

```text
find(31) → onSelect(31) → attach(user) → context.get().attach(user)
                                           └─ 首次登记时，merge 保存 0 分的快照
user.addPoints(100, …)                     ← 业务对象变为 100 分
save(user) → detectChanges(user) → DiffUtils.diff(快照, 业务对象)
           → onUpdate(user, diff) → merge(user) 刷新快照
```

这里有两个容易混淆的细节。

- **快照和正在修改的对象是两份数据。** 旧模板每次 `find` 都调用 `onSelect`。在第一次修改尚未保存时，再查可能读到数据库里的 0 分。已有快照也不会因重复 `attach` 自动刷新。
- **线程可以活得比业务操作更久。** 旧实现有针对单个 ID 的 `detach`，没有在操作结束时统一清理线程上下文。同一线程复用同一仓储时，下一次操作可能沿用上次的快照。旧版 `EntityDiff.isEmpty()` 还固定返回 `false`，即使无差异也可能触发更新。该判断在改造中一并修正。

## 3. 如何选择仓储接口

领域仓储接口决定是否追踪聚合。[TrackedRepository][tracked] 与 [Repository][repo] 之间没有继承关系。

| 领域仓储 | 继承的接口 | 调用方式 |
| --- | --- | --- |
| [CustomerUserRepository][users] | `Repository` | 直接调用 `find(id)`、`save(user)`、`remove(user)`，由业务仓储实现读写 |
| [ShoppingCartRepository][carts] | `TrackedRepository` | 调用 `find(id, work)`、`save(cart, work)`、`remove(cart, work)`，提交工作单元时执行写入 |

追踪仓储的实现继承 [AggregateRepositorySupport][support]，通过受保护的 `onSelect`、`onInsert`、`onUpdate`、`onDelete` 完成持久化。模板只提供显式接收 [UnitOfWork][work] 的公共读写方法。省略 `work` 会导致编译失败。

应用层为一次业务操作创建工作单元，在各次仓储调用之间传递同一个实例。工作单元保存聚合实例、快照和待执行的写入。

| 操作 | 调用链与结果 |
| --- | --- |
| 第一次 `find(id, work)` | `work.find` 查不到登记项，直接调用 `onSelect(id)`。找到聚合后校验 ID，`attach` 用 [SnapshotUtils][snapshot] 深拷贝原始状态，登记更新动作 |
| 再次 `find(id, work)` | 按仓储实例和 ID 命中登记项，直接返回当前对象。已登记删除时返回 `null` |
| 修改已追踪对象 | 直接调用领域方法即可。再次 `save(user, work)` 只检查追踪状态，保留第一次的快照 |
| `save(newUser, work)` | 无 ID 的新对象按引用登记，同一实例重复保存只插入一次。执行 `onInsert` 后才有数据库生成的 ID |
| `remove(user, work)` | 已有对象改为待删除，覆盖待更新动作。尚未插入的新对象直接取消新增 |
| `detach(user, work)` | 丢弃该实例的快照和待写动作，不会撤销对象在内存里的修改 |
| `work.commit()` | 先校验所有标识，再按登记顺序执行新增、差异更新或删除。更新走 `updateIfChanged → DiffUtils.diff → onUpdate`，无差异则跳过 |
| `close()` | 清空登记项，未提交的写入直接丢弃。提交成功、提交失败或提前关闭后都不能复用 |

同一工作单元可管理多个仓储。两个仓储即使都查 ID 31，也各自管理自己的对象。同一线程上创建两个工作单元，各自持有独立快照。每个工作单元限单线程使用。

自定义查询返回聚合根时也应接收 `work`。如果能先查到聚合 ID，就调用 `find(id, work)` 复用已追踪实例。直接对同一 ID 的另一个实例调用 `attach` 会抛出异常。

## 4. 使用示例

### 只读查询购物车

[ShoppingCartQueryService][cartQuery] 在工作单元内加载购物车。只读操作结束时直接关闭工作单元，无需调用 `commit()`。下面示例展示如何在关闭前读取聚合数据。当前购物车的持久化方法和详情 DTO 组装仍待实现。

```java
try (UnitOfWork work = new UnitOfWork()) {
    ShoppingCart cart = shoppingCartRepository.find(new CartId(cartId), work);
    return cart == null ? null : cart.getTotalPrice();
}
```

### 查询用户后赠送积分

以下用户示例假设将用户仓储改为 `TrackedRepository<CustomerUser, UserId>`，并让实现类继承 `AggregateRepositorySupport<CustomerUser, UserId>`。实际注册流程仍沿用第 1 节的普通仓储。

```java
@Transactional(rollbackFor = Exception.class)
public void grantPoints(UserId id) {
    try (UnitOfWork work = new UnitOfWork()) {
        CustomerUser user = users.find(id, work);
        if (user == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        user.addPoints(100, "注册用户赠送积分");
        work.commit();
    }
}
```

假设初始积分为 0，提交时 [DiffUtils][diff] 能识别 `points` 从 0 变为 100，以及 `pointsRecords` 新增一条记录。具体写哪些表、哪些列由 `onUpdate` 决定。当前业务仓储只写用户表，没有单独保存积分明细的逻辑。

### 用户已经在手里时，先建立快照

如果保留现有注册事件的执行时机，注册服务和监听器会在同一个 Spring 事务的不同阶段工作。可以分两次创建工作单元。

```java
// 注册服务中，newUser 是刚构建的无 ID 用户
try (UnitOfWork work = new UnitOfWork()) {
    users.save(newUser, work);
    work.commit();  // 执行插入并回填 ID
}
eventPublisher.publishEvent(new UserRegisteredEvent(newUser));
```

```java
// BEFORE_COMMIT 监听器中，event 是上面发布的注册事件
CustomerUser user = (CustomerUser) event.getSource();
try (UnitOfWork work = new UnitOfWork()) {
    users.attach(user, work);
    user.addPoints(100, "注册用户赠送积分");
    work.commit();
}
```

`attach` 适用于已经拿到、能代表持久化原始状态的对象。先加分再 `attach` 会把加分后的状态当成基准，提交时看不到这次变化。如果事件中的对象可能已被其他逻辑修改，应按 ID 用 `find(id, work)` 重新加载。已有 ID 的对象直接调用 `save(user, work)` 而没有先追踪，会抛出 `IllegalStateException`。

**为什么两次 `work.commit()` 仍可以一起回滚？** 每次调用只负责执行本工作单元登记的写入。只要两次写入参与同一个 Spring 事务，监听器写入失败并向外抛出异常时，事务仍可回滚之前的插入。单独使用工作单元时，`close()` 无法撤销已经执行的 SQL。

## 5. 用现有测试验证

从项目根目录运行 DDD 模块测试。

```sh
mvn -f dailymart-starter/dailymart-ddd-spring-boot-starter/pom.xml test
```

[UnitOfWorkTest][test] 用购物车和内存仓储记录读写次数。可以按以下顺序阅读。

1. `testIdentityAndDiff` 和 `testNoChanges` 验证重复查询只读一次、提交时更新一次、改回原值不更新。
2. `testIsolation` 和 `testCloseOnFailure` 验证仓储间、嵌套工作单元间以及异常退出后的隔离。
3. `testNewAndDetach`、`testRemove` 和 `testRequireSnapshot` 验证新增、取消、删除和快照前提。
4. `testCommitFailure` 验证写入失败后停止后续操作。测试使用模拟仓储，不覆盖 Spring 事务或真实数据库回滚。
5. `testTrackedRepositoryRequiresWork` 检查追踪接口与普通接口相互独立，模板不暴露单参数读写方法。`testReadOnlyQuery` 验证只读查询复用实例，关闭时没有写入。

[controller]: ../../dailymart-customer-service/dailymart-customer-interface/src/main/java/com/yitan/dailymart/module/customer/interfaces/controller/CustomerController.java
[service]: ../../dailymart-customer-service/dailymart-customer-application/src/main/java/com/yitan/dailymart/module/customer/application/service/CustomerUserService.java
[listener]: ../../dailymart-customer-service/dailymart-customer-application/src/main/java/com/yitan/dailymart/module/customer/application/listener/UserRegistrationListener.java
[users]: ../../dailymart-customer-service/dailymart-customer-domain/src/main/java/com/yitan/dailymart/module/customer/domain/repository/CustomerUserRepository.java
[customer]: ../../dailymart-customer-service/dailymart-customer-domain/src/main/java/com/yitan/dailymart/module/customer/domain/model/aggregate/CustomerUser.java
[impl]: ../../dailymart-customer-service/dailymart-customer-infrastructure/src/main/java/com/yitan/dailymart/module/customer/infrastructure/repository/CustomerUserRepositoryImpl.java
[repo]: src/main/java/com/yitan/dailymart/springboot/starter/ddd/repository/Repository.java
[carts]: ../../dailymart-cart-service/dailymart-cart-domain/src/main/java/com/yitan/dailymart/module/cart/domain/repository/ShoppingCartRepository.java
[cartQuery]: ../../dailymart-cart-service/dailymart-cart-application/src/main/java/com/yitan/dailymart/module/cart/application/service/ShoppingCartQueryService.java
[tracked]: src/main/java/com/yitan/dailymart/springboot/starter/ddd/repository/TrackedRepository.java
[work]: src/main/java/com/yitan/dailymart/springboot/starter/ddd/manager/UnitOfWork.java
[support]: src/main/java/com/yitan/dailymart/springboot/starter/ddd/manager/AggregateRepositorySupport.java
[snapshot]: src/main/java/com/yitan/dailymart/springboot/starter/ddd/util/SnapshotUtils.java
[diff]: src/main/java/com/yitan/dailymart/springboot/starter/ddd/util/DiffUtils.java
[test]: src/test/java/com/yitan/dailymart/springboot/starter/ddd/manager/UnitOfWorkTest.java
