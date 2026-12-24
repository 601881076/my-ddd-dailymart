/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.repository;

import com.yitan.dailymart.springboot.starter.ddd.manager.UnitOfWork;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

/**
 * 在显式工作单元中追踪聚合。带工作单元的操作统一在提交时写入。
 *
 * @param <T> 聚合根类型
 * @param <ID> 聚合标识类型
 */
public interface TrackedRepository<T extends Aggregate<ID>, ID extends Identifier<?>> extends Repository<T, ID> {

    /**
     * 加载并追踪聚合，同一工作单元内重复查询返回同一实例。
     *
     * @param id 聚合标识
     * @param work 当前工作单元
     * @return 聚合不存在或已登记删除时返回 null
     */
    T find(ID id, UnitOfWork work);

    /**
     * 为自定义查询得到的原始聚合创建快照，须在业务修改前调用。
     *
     * @param aggregate 已持久化的聚合
     * @param work 当前工作单元
     */
    void attach(T aggregate, UnitOfWork work);

    /**
     * 取消追踪并丢弃该实例的待写操作。
     *
     * @param aggregate 已登记的聚合
     * @param work 当前工作单元
     */
    void detach(T aggregate, UnitOfWork work);

    /**
     * 登记无标识的新聚合，或确认已有聚合由本工作单元管理。
     * <p>通过 find 或 attach 追踪的对象会在提交时自动检测变化。</p>
     *
     * @param aggregate 待保存的聚合
     * @param work 当前工作单元
     * @return 当前聚合，数据库生成的标识在提交后可用
     * @throws IllegalStateException 有标识的对象尚未被追踪或已登记删除
     */
    T save(T aggregate, UnitOfWork work);

    /**
     * 登记删除已有聚合，或取消尚未写入的新增。
     *
     * @param aggregate 待移除的聚合
     * @param work 当前工作单元
     */
    void remove(T aggregate, UnitOfWork work);
}
