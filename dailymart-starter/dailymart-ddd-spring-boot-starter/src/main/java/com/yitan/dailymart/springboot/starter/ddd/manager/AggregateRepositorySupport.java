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
import com.yitan.dailymart.springboot.starter.ddd.repository.Repository;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

/** 这个类是一个通用的支撑类，为了减少开发者的重复劳动。在用的时候需要继承这个类, 属于基础设施层（模板方法）
 * 同时需要注意：这个类由于依赖反射实现变更追踪，对于简单的领域模型是不需要继承此模版类的
 */
@Slf4j
public abstract class AggregateRepositorySupport<T extends Aggregate<ID>, ID extends Identifier<?>> implements Repository<T, ID> {
    
    @Getter
    private final Class<T> targetClass;
    
    // 让 AggregateManager 去维护 Snapshot
    @Getter(AccessLevel.PROTECTED)
    private final AggregateManager<T, ID> aggregateManager;
    
    protected AggregateRepositorySupport(Class<T> targetClass) {
        this.targetClass = targetClass;
        this.aggregateManager = AggregateManagerFactory.newInstance(targetClass);
    }
    
    /** Attach的操作就是让Aggregate可以被追踪 */
    @Override
    public void attach(@NotNull T aggregate) {
        this.aggregateManager.attach(aggregate);
    }
    
    /** Detach的操作就是让Aggregate停止追踪 */
    @Override
    public void detach(@NotNull T aggregate) {
        this.aggregateManager.detach(aggregate);
    }
    
    @Override
    public T find(@NotNull ID id) {
        T aggregate = this.onSelect(id);
        if (aggregate != null) {
            // 这里的就是让查询出来的对象能够被追踪。
            // 如果自己实现了一个定制查询接口，要记得单独调用attach。
            this.attach(aggregate);
        }
        return aggregate;
    }
    
    @Override
    public void remove(@NotNull T aggregate) {
        this.onDelete(aggregate);
        // 删除停止追踪
        this.detach(aggregate);
    }
    
    @Override
    public T save(@NotNull T aggregate) {
        // 如果没有 ID，直接插入
        if (aggregate.getId() == null) {
            this.onInsert(aggregate);
            this.attach(aggregate);
            return aggregate;
        }
        // 做 Diff
        EntityDiff diff = null;
        try {
            // find(aggregate.getId());
            diff = aggregateManager.detectChanges(aggregate);
        } catch (IllegalAccessException e) {
            log.error("An error occurred while saving the aggregate", e);
        }
        
        if (diff == null || diff.isEmpty()) {
            return aggregate;
        }
        
        // 调用 UPDATE
        this.onUpdate(aggregate, diff);
        
        // 最终将 DB 带来的变化更新回 AggregateManager
        aggregateManager.merge(aggregate);
        
        return aggregate;
    }
    
    /** 这几个方法是继承的子类应该去实现的 */
    protected abstract void onInsert(T aggregate);
    
    protected abstract T onSelect(ID id);
    
    protected abstract void onUpdate(T aggregate, EntityDiff diff);
    
    protected abstract void onDelete(T aggregate);
    
    // public void setAggregateManager(AggregateManager<T, ID> aggregateManager) {
    // this.aggregateManager = aggregateManager;
    // }
}
