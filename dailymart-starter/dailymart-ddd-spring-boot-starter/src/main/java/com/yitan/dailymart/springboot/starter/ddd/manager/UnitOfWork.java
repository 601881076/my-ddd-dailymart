package com.yitan.dailymart.springboot.starter.ddd.manager;

import com.google.common.base.Equivalence;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;
import com.yitan.dailymart.springboot.starter.ddd.util.SnapshotUtils;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 管理一次业务操作中多个仓储的聚合实例、快照和待写操作。
 * <p>每次操作单独创建，限单线程使用。提交时按登记顺序执行写入，数据库事务由调用方管理。
 * 成功、失败或提前关闭后都不能复用该工作单元。</p>
 */
public final class UnitOfWork implements AutoCloseable {

    private final Map<Key, Change> changes = new LinkedHashMap<>();
    private boolean closed;

    /**
     * 按仓储实例隔离标识空间，未分配标识的新增对象按引用区分。
     */
    private record Key(Equivalence.Wrapper<Object> owner, Object id) {
    }

    /**
     * 写入动作持有原始快照或新增、删除所需的实例。
     */
    private record Change(Aggregate<?> aggregate, Runnable write, boolean deleted) {
    }

    /**
     * 加载聚合并复用当前工作单元内的已追踪实例。
     *
     * @param repository 负责加载和写入的仓储
     * @param id 聚合标识
     * @param <T> 聚合根类型
     * @param <ID> 聚合标识类型
     * @return 已登记删除或查无数据时返回 null
     */
    <T extends Aggregate<ID>, ID extends Identifier<?>> T find(
            AggregateRepositorySupport<T, ID> repository, ID id) {
        checkOpen();
        Key key = new Key(Equivalence.identity().wrap(repository), Objects.requireNonNull(id));
        Change change = changes.get(key);
        if (change != null) {
            return change.deleted() ? null : repository.getTargetClass().cast(change.aggregate());
        }
        T aggregate = repository.find(id);
        if (aggregate != null) {
            if (!id.equals(aggregate.getId())) {
                throw new IllegalStateException("查询结果的聚合标识与请求不一致");
            }
            attach(repository, aggregate);
        }
        return aggregate;
    }

    /**
     * 保存首次加载的快照，重复登记同一实例时保留原始基准。
     *
     * @param repository 聚合仓储
     * @param aggregate 修改前的聚合
     * @param <T> 聚合根类型
     * @param <ID> 聚合标识类型
     * @throws IllegalStateException 快照创建失败或标识已被其他实例占用
     */
    <T extends Aggregate<ID>, ID extends Identifier<?>> void attach(
            AggregateRepositorySupport<T, ID> repository, T aggregate) {
        Objects.requireNonNull(aggregate.getId(), "建立快照需要聚合标识");
        Key key = keyOf(repository, aggregate);
        if (changes.containsKey(key)) {
            requireTracked(key);
            return;
        }
        try {
            T snapshot = SnapshotUtils.snapshot(aggregate);
            Runnable update = () -> repository.updateIfChanged(snapshot, aggregate);
            changes.put(key, new Change(aggregate, update, false));
        } catch (IOException | ClassNotFoundException ex) {
            throw new IllegalStateException("无法创建聚合快照", ex);
        }
    }

    /**
     * 登记新增或校验已有聚合的追踪状态。
     *
     * @param repository 聚合仓储
     * @param aggregate 待保存的聚合
     * @param <T> 聚合根类型
     * @param <ID> 聚合标识类型
     * @throws IllegalStateException 已有聚合缺少原始快照或已登记删除
     */
    <T extends Aggregate<ID>, ID extends Identifier<?>> void save(
            AggregateRepositorySupport<T, ID> repository, T aggregate) {
        Key key = keyOf(repository, aggregate);
        if (aggregate.getId() != null) {
            requireTracked(key);
            return;
        }
        changes.putIfAbsent(key, new Change(aggregate, () -> repository.onInsert(aggregate), false));
    }

    /**
     * 删除覆盖同一聚合的待更新操作，新增后删除则取消写入。
     *
     * @param repository 聚合仓储
     * @param aggregate 待删除的聚合
     * @param <T> 聚合根类型
     * @param <ID> 聚合标识类型
     */
    <T extends Aggregate<ID>, ID extends Identifier<?>> void remove(
            AggregateRepositorySupport<T, ID> repository, T aggregate) {
        Key key = keyOf(repository, aggregate);
        if (aggregate.getId() == null) {
            changes.remove(key);
            return;
        }
        changes.put(key, new Change(aggregate, () -> repository.onDelete(aggregate), true));
    }

    /**
     * 丢弃指定实例的快照和待写操作。
     *
     * @param repository 聚合仓储
     * @param aggregate 要解除追踪的实例
     */
    void detach(AggregateRepositorySupport<?, ?> repository, Aggregate<?> aggregate) {
        changes.remove(keyOf(repository, aggregate));
    }

    /**
     * 为聚合定位记录，防止同一标识的不同实例互相覆盖。
     *
     * @param repository 聚合仓储
     * @param aggregate 当前实例
     * @return 聚合在工作单元中的键
     * @throws IllegalStateException 同一标识已关联其他实例
     */
    private Key keyOf(AggregateRepositorySupport<?, ?> repository, Aggregate<?> aggregate) {
        checkOpen();
        Key key = new Key(Equivalence.identity().wrap(repository), identityOf(aggregate));
        Change existing = changes.get(key);
        if (existing != null && existing.aggregate() != aggregate) {
            throw new IllegalStateException("同一聚合标识已关联其他实例");
        }
        return key;
    }

    /**
     * 按标识匹配已有聚合，新增对象在分配标识前按引用匹配。
     *
     * @param aggregate 当前聚合
     * @return 工作单元内用于匹配的身份
     */
    private Object identityOf(Aggregate<?> aggregate) {
        Identifier<?> id = aggregate.getId();
        return id == null ? Equivalence.identity().wrap(aggregate) : id;
    }

    /**
     * 确认聚合有可用于比较的快照。
     *
     * @param key 工作单元中的聚合键
     * @throws IllegalStateException 聚合未追踪或已登记删除
     */
    private void requireTracked(Key key) {
        Change change = changes.get(key);
        if (change == null || change.deleted()) {
            throw new IllegalStateException("请在修改前通过 find 或 attach 追踪聚合，已删除的聚合不能保存");
        }
    }

    /**
     * 执行待写操作并释放快照。多个写入需要原子性时，由应用层开启事务。
     *
     * @throws IllegalStateException 工作单元已经关闭、聚合标识被修改或聚合无法比较
     */
    public void commit() {
        checkOpen();
        closed = true;
        try {
            // 在执行第一条写入前检查全部标识，防止删除或更新错误的记录。
            changes.forEach((key, change) -> {
                if (!key.id().equals(identityOf(change.aggregate()))) {
                    throw new IllegalStateException("追踪期间不能修改聚合标识");
                }
            });
            for (Change change : changes.values()) {
                change.write().run();
            }
        } finally {
            changes.clear();
        }
    }

    /**
     * 释放快照并丢弃尚未执行的写入，可重复关闭。
     */
    @Override
    public void close() {
        closed = true;
        changes.clear();
    }

    /**
     * 校验工作单元仍可使用。
     *
     * @throws IllegalStateException 工作单元已经提交或关闭
     */
    private void checkOpen() {
        if (closed) {
            throw new IllegalStateException("工作单元已经提交或关闭");
        }
    }
}
