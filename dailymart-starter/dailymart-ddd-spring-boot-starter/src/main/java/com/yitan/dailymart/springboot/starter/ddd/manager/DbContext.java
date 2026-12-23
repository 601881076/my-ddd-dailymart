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
import com.yitan.dailymart.springboot.starter.ddd.util.DiffUtils;
import com.yitan.dailymart.springboot.starter.ddd.util.ReflectionUtils;
import com.yitan.dailymart.springboot.starter.ddd.util.SnapshotUtils;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DbContext<T extends Aggregate<ID>, ID extends Identifier<?>> {
    
    private final Class<? extends T> targetClass;
    private final Map<ID, T> aggregateMap = new HashMap<>();
    
    public DbContext(Class<? extends T> targetClass) {
        this.targetClass = targetClass;
    }
    
    public void attach(T aggregate) {
        ID id = aggregate.getId();
        if (id == null || aggregateMap.containsKey(id)) {
            return;
        }

        this.merge(aggregate);
    }
    
    public void detach(T aggregate) {
        if (aggregate.getId() != null) {
            aggregateMap.remove(aggregate.getId());
        }
    }
    
    public EntityDiff detectChanges(T aggregate) throws IllegalAccessException {
        if (aggregate.getId() == null) {
            return EntityDiff.EMPTY;
        }
        T snapshot = aggregateMap.get(aggregate.getId());
        if (snapshot == null) {
            attach(aggregate);
            snapshot = aggregateMap.get(aggregate.getId());
        }
        return DiffUtils.diff(snapshot, aggregate);
    }
    
    public T find(ID id) {
        return aggregateMap.get(id);
    }
    
    public void merge(T aggregate) {

        ID id = aggregate.getId();
        if (id == null) {
            return;
        }

        T snapshot = null;
        try {
            snapshot = SnapshotUtils.snapshot(aggregate);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        aggregateMap.put(id, snapshot);

    }
    
    public void setId(T aggregate, ID id) {
        ReflectionUtils.writeField("id", aggregate, id);
    }
}
