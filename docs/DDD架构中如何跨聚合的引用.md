# DDD架构中如何跨聚合的引用

在 DailyMart 的购物车聚合根里，有两个看起来很相似的 ID。为什么购物车自己的 ID 用了 `CartId`，客户的 ID 却用了 `Long`？如果把它改成 `CustomerId`，还算通过 ID 引用其他聚合吗？

**算。** 只要购物车保存的是客户标识，`Long` 和 `CustomerId` 都能表达跨聚合引用。两者的区别在于，编译器能否帮我们区分客户 ID 和其他业务 ID。

## 一、从购物车里的三种关系说起

先看 [ShoppingCart](../dailymart-cart-service/dailymart-cart-domain/src/main/java/com/yitan/dailymart/module/cart/domain/aggregate/ShoppingCart.java) 的核心字段。

```java
public class ShoppingCart implements Aggregate<CartId> {
    private CartId id;
    private Long customerId;
    private List<CartItem> cartItems;
    // 其余字段和方法省略
}
```

| 字段 | 回答的问题 | 在模型中的角色 |
| --- | --- | --- |
| `CartId id` | 这是哪一辆购物车？ | 当前聚合根的标识 |
| `List<CartItem> cartItems` | 购物车里有哪些商品，各有多少件？ | 聚合内部的实体集合 |
| `Long customerId` | 这辆购物车属于谁？ | 指向客户聚合根的标识 |

理解这三种关系，最直接的办法是看一次业务操作。

用户把一件商品的数量从 1 改为 3，购物车需要找到对应的购物项、修改数量，并据此计算总金额。这些数据由购物车一起管理，所以它直接持有 `CartItem` 对象。

同一位用户修改昵称时，购物车不需要跟着更新。即使购物车被清空，客户账号也依然存在。客户有自己独立的生命周期和业务规则。购物车只需要记住归属关系，保存客户 ID 就够了。

这就是 DDD 中常用的做法——**聚合内部由聚合根管理实体，跨聚合关联优先保存对方聚合根的标识。**

## 二、为什么项目用了 Long？

在 DailyMart 中，`ShoppingCart` 实现了 `Aggregate<CartId>`。项目的聚合接口要求自身标识实现 `Identifier`，因此 `getId()` 返回 `CartId`。这个泛型约束只作用于购物车自身的标识，并没有规定 `customerId` 的类型。

再看 [ShoppingCartRepositoryImpl](../dailymart-cart-service/dailymart-cart-infrastructure/src/main/java/com/yitan/dailymart/module/cart/infrastructure/repository/ShoppingCartRepositoryImpl.java) 中恢复购物车归属关系的代码。

```java
.customerId(shoppingCartDO.getUserId())
```

仓储直接把持久化对象中的 `userId` 交给购物车。这样写很简单，购物车领域也无需引入客户领域模块。代价是 Java 只知道它是一个 `Long`。

假设应用服务有一个添加商品的方法，调用方手里正好有两个 `Long`。

```java
Long customerId = 1001L;
Long skuId = 9008L;

addItem(customerId, skuId); // 正确
addItem(skuId, customerId); // 顺序颠倒，编译仍能通过
```

如果方法签名改成 `addItem(CustomerId customerId, SkuId skuId)`，传反这两个类型的参数就会在编译期报错。这是引入强类型 ID 最直接的收益。

## 三、CustomerId 应该定义在哪里？

这里需要区分两个边界。**聚合边界**决定哪些对象一起维护业务规则。**限界上下文**决定一套领域模型和业务术语在哪个范围内适用。一个限界上下文可以包含多个聚合，所以跨聚合并不一定跨上下文。

如果两个聚合在同一个上下文里，对客户身份的理解也一致，通常可以共用一个 `CustomerId`。没有必要为每个聚合各写一份。

DailyMart 的例子还涉及另一个边界。原版项目（`com.jianzh5`）把客户和购物车分在不同的领域模块中，客户聚合根 `CustomerUser` 使用的标识叫 `UserId`。如果购物车直接导入这个类，就会从编译期开始依赖客户领域模块。

| 购物车中的写法 | 编译器能区分 ID 类型 | 是否直接依赖客户领域模块 | 主要取舍 |
| --- | --- | --- | --- |
| `Long customerId` | 否 | 否 | 代码少，调用方要自己保证参数含义正确 |
| 客户领域的 `UserId customerId` | 是 | 是 | 复用已有类型，客户领域的类型变更可能影响购物车 |
| 购物车领域的 `CustomerId customerId` | 是 | 否 | 保留类型安全，需要在边界做一次转换 |

对于独立演进的购物车和客户模块，如果客户 ID 经常与 SKU ID、购物项 ID 一起出现，我会选择第三种方案。

## 四、在购物车领域定义 CustomerId

下面是一种可选改法。以本项目的 Java 17 和 `Identifier<Long>` 接口为例，可以在购物车领域的 `valueobject` 包中定义一个值对象。

```java
package com.yitan.dailymart.module.cart.domain.valueobject;

import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;
import java.util.Objects;

public record CustomerId(Long value) implements Identifier<Long> {
    public CustomerId {
        Objects.requireNonNull(value, "客户 ID 不能为空");
    }

    @Override
    public Long getValue() {
        return value;
    }
}
```

这里的非空校验保证每个已创建的 `CustomerId` 都包含一个值。购物车是否必须绑定客户，则由购物车的创建规则决定。如果业务支持游客购物车，还需要明确登录前如何标识购物车的归属。

聚合根中的字段随之改为：

```java
private CartId id;
private CustomerId customerId;
```

仓储读取数据时包装标识，写入时再取出底层值。以已绑定客户的购物车为例，两处映射分别是：

```java
// 读取时，在 ShoppingCart.builder() 中设置归属
.customerId(new CustomerId(shoppingCartDO.getUserId()))
```

```java
// 写入时，恢复持久化对象需要的 Long
shoppingCartDO.setUserId(shoppingCart.getCustomerId().getValue());
```

数据库仍然可以使用原来的数值字段。客户领域的 `UserId(1001)` 和购物车领域的 `CustomerId(1001)` 可以指向同一位客户。两边仍需约定这个数值代表谁，尤其要确认用户账号与客户身份是否一一对应。仅靠类型包装无法保证这层映射正确。

## 五、只保存客户 ID，页面怎么展示客户昵称？

假设购物车页面要显示“张三的购物车”，可以由应用层或专门的查询服务组装页面数据。

1. 读取购物车，取得 `customerId` 和购物项。
2. 用 `customerId` 通过客户查询接口获取昵称，或从本地读模型查询。
3. 将昵称和购物车信息组合成页面需要的 DTO。

这样，查询页面可以展示完整信息，修改商品数量、计算总价等操作仍然只依赖购物车自身的数据。

## 六、回到最初的问题

判断一个字段该怎么设计，可以依次问三个问题。

1. **谁负责维护它的业务规则？** 购物项由购物车管理，可以直接持有。客户由客户聚合管理，购物车保存客户 ID 即可。
2. **这个 ID 容易和其他 ID 混用吗？** 如果容易，使用 `CustomerId` 可以让编译器帮忙检查。
3. **这两个聚合是否共享同一套领域模型？** 同一上下文可以复用标识类型。跨上下文时，可以在本地定义类型，并在边界完成转换。

**通过 ID 引用解决的是聚合之间如何关联，使用强类型 ID 解决的是代码如何准确表达这段关联。** 在购物车里写下 `private CustomerId customerId;`，两件事可以同时做到。
