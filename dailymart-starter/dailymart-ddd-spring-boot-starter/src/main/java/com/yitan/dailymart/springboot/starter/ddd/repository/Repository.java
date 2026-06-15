package com.yitan.dailymart.springboot.starter.ddd.repository;

import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

/**
 * Description
 * 仓储层的公共接口
 *
 * Author tanyi
 * Date 2026/6/15
 * Version 1.0
 **/
public interface Repository<T extends Aggregate<ID>, ID extends Identifier<?>> {

    /**
     * 将一个 Aggregate 附属到一个 Repository ，让它变为可追踪。
     * Change-Tracking在下文会讲，非必须
     *
     * @param aggregate 聚合根
     */
    default void attach(T aggregate) {

    }

    /**
     * 解除一个 Aggregate 的追踪
     * Change-Tracking在下文会讲，非必须
     *
     * @param aggregate 聚合根
     */
    default void detach(T aggregate) {

    }

    /**
     * 将一个Aggregate从Repository移除
     * 操作后的aggregate对象自动取消追踪
     */
    default void remove(T aggregate) {

    }

    /**
     * 通过ID寻找Aggregate。
     * 找到的Aggregate自动是可追踪的
     */
    T find(ID id);

    /**
     * 保存一个Aggregate
     * 保存后自动重置追踪条件
     */
    T save(T aggregate);
}
