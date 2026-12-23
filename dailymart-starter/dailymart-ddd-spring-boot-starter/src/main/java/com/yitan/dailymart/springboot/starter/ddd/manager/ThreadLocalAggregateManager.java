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

public class ThreadLocalAggregateManager<T extends Aggregate<ID>, ID extends Identifier<?>> implements AggregateManager<T, ID> {
    
    private final ThreadLocal<DbContext<T, ID>> context;
    // private Class<? extends T> targetClass;
    
    public ThreadLocalAggregateManager(Class<? extends T> targetClass) {
        // this.targetClass = targetClass;
        this.context = ThreadLocal.withInitial(() -> new DbContext<>(targetClass));
    }
    
    @Override
    public void attach(T aggregate) {
        context.get().attach(aggregate);
    }
    
    @Override
    public void attach(T aggregate, ID id) {
        context.get().setId(aggregate, id);
        context.get().attach(aggregate);
    }
    
    @Override
    public void detach(T aggregate) {
        context.get().detach(aggregate);
    }
    
    @Override
    public T find(ID id) {
        return context.get().find(id);
    }
    
    @Override
    public EntityDiff detectChanges(T aggregate) throws IllegalAccessException {
        return context.get().detectChanges(aggregate);
    }
    
    @Override
    public void merge(T aggregate) {
        context.get().merge(aggregate);
    }
}
