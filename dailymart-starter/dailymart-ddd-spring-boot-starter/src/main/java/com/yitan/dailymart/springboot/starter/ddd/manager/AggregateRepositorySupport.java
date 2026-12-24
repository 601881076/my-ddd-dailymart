/*
 * DailyMart
 */

/*
 * DailyMart is a microservice-based e-commerce project implemented
 * with Domain-Driven Design (DDD).
 * Copyright (C) 2023 Java日知录
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.yitan.dailymart.springboot.starter.ddd.manager;

import com.yitan.dailymart.springboot.starter.ddd.diff.EntityDiff;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;
import com.yitan.dailymart.springboot.starter.ddd.repository.TrackedRepository;
import com.yitan.dailymart.springboot.starter.ddd.util.DiffUtils;
import lombok.Getter;

import java.util.Objects;

/**
 * 无状态仓储模板。普通方法直接读写，传入工作单元的方法在提交时统一写入。
 *
 * @param <T> 聚合根类型
 * @param <ID> 聚合标识类型
 */
public abstract class AggregateRepositorySupport<T extends Aggregate<ID>, ID extends Identifier<?>> implements TrackedRepository<T, ID> {

    @Getter
    private final Class<T> targetClass;

    /**
     * 指定仓储管理的聚合类型。
     *
     * @param targetClass 聚合根类型
     */
    protected AggregateRepositorySupport(Class<T> targetClass) {
        this.targetClass = Objects.requireNonNull(targetClass);
    }

    /**
     * 直接读取聚合，供无追踪查询使用。
     *
     * @param id 聚合标识
     * @return 查询结果，未找到时返回 null
     */
    @Override
    public T find(ID id) {
        return onSelect(Objects.requireNonNull(id));
    }

    /**
     * 立即保存聚合。已有聚合重新查询持久化状态作为比较基准。
     *
     * @param aggregate 待保存的聚合
     * @return 已保存的聚合
     * @throws IllegalStateException 找不到原始记录或比较失败
     */
    @Override
    public T save(T aggregate) {
        ID id = aggregate.getId();
        if (id == null) {
            onInsert(aggregate);
            return aggregate;
        }
        T original = onSelect(id);
        if (original == null) {
            throw new IllegalStateException("无法找到待更新聚合的原始记录");
        }
        updateIfChanged(original, aggregate);
        return aggregate;
    }

    /**
     * 立即删除聚合。
     *
     * @param aggregate 待删除的聚合
     */
    @Override
    public void remove(T aggregate) {
        onDelete(aggregate);
    }

    /**
     * 比较原始状态与当前状态，仅持久化发生变化的聚合。
     *
     * @param original 聚合原始状态
     * @param current 当前聚合
     * @throws IllegalStateException 标识发生变化或无法读取待比较字段
     */
    void updateIfChanged(T original, T current) {
        if (!Objects.equals(original.getId(), current.getId())) {
            throw new IllegalStateException("追踪期间不能修改聚合标识");
        }
        try {
            EntityDiff diff = DiffUtils.diff(original, current);
            if (!diff.isEmpty()) {
                onUpdate(current, diff);
            }
        } catch (IllegalAccessException ex) {
            throw new IllegalStateException("无法比较聚合快照", ex);
        }
    }

    /**
     * 加载并追踪聚合。
     *
     * @param id 聚合标识
     * @param work 当前工作单元
     * @return 当前工作单元中的聚合，未找到时返回 null
     */
    @Override
    public T find(ID id, UnitOfWork work) {
        return work.find(this, id);
    }

    /**
     * 追踪自定义查询返回的原始聚合。
     *
     * @param aggregate 原始聚合
     * @param work 当前工作单元
     */
    @Override
    public void attach(T aggregate, UnitOfWork work) {
        work.attach(this, aggregate);
    }

    /**
     * 解除追踪并取消待写操作。
     *
     * @param aggregate 已追踪聚合
     * @param work 当前工作单元
     */
    @Override
    public void detach(T aggregate, UnitOfWork work) {
        work.detach(this, aggregate);
    }

    /**
     * 登记待保存的聚合。
     *
     * @param aggregate 新增或已追踪的聚合
     * @param work 当前工作单元
     * @return 当前聚合
     */
    @Override
    public T save(T aggregate, UnitOfWork work) {
        work.save(this, aggregate);
        return aggregate;
    }

    /**
     * 登记删除或取消新增。
     *
     * @param aggregate 待移除的聚合
     * @param work 当前工作单元
     */
    @Override
    public void remove(T aggregate, UnitOfWork work) {
        work.remove(this, aggregate);
    }

    /**
     * 插入聚合并回填生成的标识。
     *
     * @param aggregate 新聚合
     */
    protected abstract void onInsert(T aggregate);

    /**
     * 按标识重建完整聚合。
     *
     * @param id 聚合标识
     * @return 加载的聚合，未找到时返回 null
     */
    protected abstract T onSelect(ID id);

    /**
     * 按差异更新聚合。
     *
     * @param aggregate 当前聚合
     * @param diff 与原始状态的差异
     */
    protected abstract void onUpdate(T aggregate, EntityDiff diff);

    /**
     * 删除聚合及其明细。
     *
     * @param aggregate 待删除的聚合
     */
    protected abstract void onDelete(T aggregate);
}
