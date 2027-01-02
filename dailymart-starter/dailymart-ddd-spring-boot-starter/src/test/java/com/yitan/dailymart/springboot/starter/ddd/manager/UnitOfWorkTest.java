/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.manager;

import com.yitan.dailymart.springboot.starter.ddd.diff.DiffType;
import com.yitan.dailymart.springboot.starter.ddd.diff.EntityDiff;
import com.yitan.dailymart.springboot.starter.ddd.diff.ListDiff;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Entity;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;
import com.yitan.dailymart.springboot.starter.ddd.repository.Repository;
import com.yitan.dailymart.springboot.starter.ddd.repository.TrackedRepository;
import junit.framework.TestCase;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * 验证显式工作单元的快照隔离、差异写入和结束行为。
 */
public class UnitOfWorkTest extends TestCase {

    private static final Id ID = new Id(1);
    private final Store store = new Store();

    /**
     * 同一标识只加载一次，重复登记和保存都保留最初的快照。
     */
    public void testIdentityAndDiff() {
        TrackedRepository<Cart, Id> carts = store;
        try (UnitOfWork work = new UnitOfWork()) {
            Cart cart = carts.find(ID, work);
            cart.count = 5;
            carts.attach(cart, work);
            assertSame(cart, carts.find(new Id(1), work));
            carts.save(cart, work);
            carts.save(cart, work);
            assertEquals(1, store.reads);
            assertEquals(0, store.updates);
            work.commit();
        }
        assertEquals(1, store.updates);
        assertEquals(2, store.diff.getDiff("count").getOldValue());
        assertEquals(5, store.diff.getDiff("count").getNewValue());
    }

    /**
     * 已追踪聚合的明细增删改在提交时自动写入。
     */
    public void testChildChanges() {
        try (UnitOfWork work = new UnitOfWork()) {
            Cart cart = store.find(ID, work);
            cart.lines.set(0, new Line(ID, 3));
            cart.lines.remove(1);
            cart.lines.add(new Line(new Id(3), 1));
            work.commit();
        }
        ListDiff lines = (ListDiff) store.diff.getDiff("lines");
        assertEquals(3, lines.size());
        assertEquals(DiffType.MODIFIED, lines.get(0).getType());
        assertEquals(DiffType.ADDED, lines.get(1).getType());
        assertEquals(DiffType.REMOVED, lines.get(2).getType());
    }

    /**
     * 无变化和修改后恢复原值都跳过更新。
     */
    public void testNoChanges() {
        try (UnitOfWork work = new UnitOfWork()) {
            Cart cart = store.find(ID, work);
            cart.count++;
            cart.count--;
            work.commit();
        }
        assertEquals(0, store.updates);
    }

    /**
     * 不同仓储和嵌套工作单元各自管理同一标识。
     */
    public void testIsolation() {
        Store other = new Store();
        try (UnitOfWork outer = new UnitOfWork()) {
            Cart first = store.find(ID, outer);
            Cart second = other.find(ID, outer);
            assertNotSame(first, second);
            first.count = 4;
            second.count = 5;
            try (UnitOfWork inner = new UnitOfWork()) {
                Cart separate = store.find(ID, inner);
                assertNotSame(first, separate);
                assertEquals(2, separate.count);
                inner.commit();
            }
            assertEquals(0, store.updates);
            outer.commit();
        }
        assertEquals(4, store.diff.getDiff("count").getNewValue());
        assertEquals(5, other.diff.getDiff("count").getNewValue());
    }

    /**
     * 新增按实例去重，取消新增和解除追踪都不写库。
     */
    public void testNewAndDetach() {
        Cart first = new Cart(null);
        Cart second = new Cart(null);
        Cart canceled = new Cart(null);
        try (UnitOfWork work = new UnitOfWork()) {
            store.save(first, work);
            store.save(first, work);
            store.save(second, work);
            store.save(canceled, work);
            store.remove(canceled, work);
            Cart loaded = store.find(ID, work);
            loaded.count++;
            store.detach(loaded, work);
            assertNull(first.id);
            work.commit();
        }
        assertEquals(2, store.inserts);
        assertNotNull(first.id);
        assertNotNull(second.id);
        assertNull(canceled.id);
        assertEquals(0, store.updates);
        assertEquals(0, store.deletes);
    }

    /**
     * 删除优先于修改，重复删除只执行一次。
     */
    public void testRemove() {
        try (UnitOfWork work = new UnitOfWork()) {
            Cart cart = store.find(ID, work);
            cart.count++;
            store.remove(cart, work);
            store.remove(cart, work);
            assertNull(store.find(ID, work));
            expectFailure(() -> store.save(cart, work));
            assertEquals(0, store.deletes);
            work.commit();
            expectFailure(work::commit);
        }
        assertEquals(1, store.deletes);
        assertEquals(0, store.updates);
    }

    /**
     * 异常退出不提交，下次操作不会看到遗留快照。
     */
    public void testCloseOnFailure() {
        UnitOfWork failed = new UnitOfWork();
        try (failed) {
            store.find(ID, failed).count = 100;
            store.save(new Cart(null), failed);
            throw new IllegalArgumentException("业务失败");
        } catch (IllegalArgumentException ex) {
            assertEquals("业务失败", ex.getMessage());
        }
        expectFailure(failed::commit);
        expectFailure(() -> store.find(ID, failed));
        try (UnitOfWork next = new UnitOfWork()) {
            assertEquals(2, store.find(ID, next).count);
            next.commit();
        }
        assertEquals(2, store.reads);
        assertEquals(0, store.inserts);
        assertEquals(0, store.updates);
    }

    /**
     * 保存已有聚合需要原始快照，不能覆盖已登记的另一个实例。
     */
    public void testRequireSnapshot() {
        try (UnitOfWork work = new UnitOfWork()) {
            Cart custom = new Cart(ID);
            expectFailure(() -> store.save(custom, work));
            store.attach(custom, work);
            expectFailure(() -> store.attach(new Cart(ID), work));
            custom.count++;
            work.commit();
        }
        assertEquals(0, store.reads);
        assertEquals(1, store.updates);
    }

    /**
     * 序列化失败保留原因，写库失败后关闭工作单元并停止后续写入。
     */
    public void testCommitFailure() {
        try (UnitOfWork work = new UnitOfWork()) {
            Cart broken = new Cart(ID);
            broken.extra = new Object();
            IllegalStateException error = expectFailure(() -> store.attach(broken, work));
            assertNotNull(error.getCause());
            store.find(ID, work).count++;
            store.save(new Cart(null), work);
            store.rejectWrite = true;
            assertEquals("更新失败", expectFailure(work::commit).getMessage());
            expectFailure(work::commit);
            expectFailure(() -> store.find(ID, work));
        }
        assertEquals(0, store.inserts);
    }

    /**
     * 删除登记后修改标识时，任何写入都不应开始。
     */
    public void testChangedIdentity() {
        try (UnitOfWork work = new UnitOfWork()) {
            store.save(new Cart(null), work);
            Cart cart = store.find(ID, work);
            store.remove(cart, work);
            cart.id = new Id(99);
            expectFailure(work::commit);
        }
        assertEquals(0, store.inserts);
        assertEquals(0, store.deletes);
    }

    /**
     * 追踪仓储和模板均不允许省略工作单元。
     */
    public void testTrackedRepositoryRequiresWork() {
        assertFalse(Repository.class.isAssignableFrom(TrackedRepository.class));
        for (Method method : AggregateRepositorySupport.class.getMethods()) {
            if (List.of("find", "save", "remove").contains(method.getName())) {
                assertEquals(method.toString(), 2, method.getParameterCount());
                assertEquals(method.toString(), UnitOfWork.class, method.getParameterTypes()[1]);
            }
        }
    }

    /**
     * 只读查询也复用已追踪的实例，退出时无需提交。
     */
    public void testReadOnlyQuery() {
        try (UnitOfWork work = new UnitOfWork()) {
            Cart cart = store.find(ID, work);
            assertNotNull(cart);
            assertSame(cart, store.find(new Id(1), work));
        }
        assertEquals(1, store.reads);
        assertEquals(0, store.updates);
        assertEquals(0, store.inserts);
        assertEquals(0, store.deletes);
    }

    /**
     * 执行预计会失败的工作单元操作。
     *
     * @param action 操作
     * @return 捕获的状态异常
     */
    private IllegalStateException expectFailure(Runnable action) {
        try {
            action.run();
        } catch (IllegalStateException ex) {
            return ex;
        }
        throw new AssertionError("预期抛出状态异常");
    }

    /**
     * 测试聚合和明细的标识。
     */
    private record Id(Integer getValue) implements Identifier<Integer> {
    }

    /**
     * 购物车明细。
     */
    private record Line(Id getId, int quantity) implements Entity<Id> {
    }

    /**
     * 测试购物车聚合。
     */
    private static final class Cart implements Aggregate<Id> {

        private Id id;
        private int count = 2;
        private Object extra;
        private final List<Line> lines = new ArrayList<>(List.of(new Line(ID, 1), new Line(new Id(2), 1)));

        /**
         * 构建购物车。
         *
         * @param id 购物车标识
         */
        Cart(Id id) {
            this.id = id;
        }

        /**
         * 获取标识。
         *
         * @return 购物车标识
         */
        @Override
        public Id getId() {
            return id;
        }
    }

    /**
     * 记录持久化调用，模拟每次查询从数据库重建聚合。
     */
    private static final class Store extends AggregateRepositorySupport<Cart, Id> {

        private int reads;
        private int inserts;
        private int updates;
        private int deletes;
        private boolean rejectWrite;
        private EntityDiff diff;

        /**
         * 创建购物车仓储。
         */
        Store() {
            super(Cart.class);
        }

        /**
         * 记录新增并回填标识。
         *
         * @param aggregate 新购物车
         */
        @Override
        protected void onInsert(Cart aggregate) {
            aggregate.id = new Id(100 + ++inserts);
        }

        /**
         * 模拟查询。
         *
         * @param id 购物车标识
         * @return 重建的购物车
         */
        @Override
        protected Cart onSelect(Id id) {
            reads++;
            return new Cart(id);
        }

        /**
         * 记录更新差异。
         *
         * @param aggregate 购物车
         * @param diff 字段差异
         * @throws IllegalStateException 模拟更新失败
         */
        @Override
        protected void onUpdate(Cart aggregate, EntityDiff diff) {
            if (rejectWrite) {
                throw new IllegalStateException("更新失败");
            }
            updates++;
            this.diff = diff;
        }

        /**
         * 记录删除。
         *
         * @param aggregate 购物车
         */
        @Override
        protected void onDelete(Cart aggregate) {
            deletes++;
        }
    }
}
