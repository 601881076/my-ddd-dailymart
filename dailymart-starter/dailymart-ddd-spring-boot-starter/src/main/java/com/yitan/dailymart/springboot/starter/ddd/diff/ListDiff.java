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

package com.yitan.dailymart.springboot.starter.ddd.diff;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListDiff extends AbstractList<Diff> implements Diff {
    
    private List<?> oldValue;
    private List<?> newValue;
    
    private DiffType type;
    
    private List<Diff> diffs = new ArrayList<>();
    
    @Override
    public Diff get(int index) {
        return diffs.get(index);
    }
    
    @Override
    public Iterator<Diff> iterator() {
        return new InnerIterator<>(diffs);
    }
    
    @Override
    public int size() {
        return diffs.size();
    }
    
    @Override
    public Object getOldValue() {
        return null;
    }
    
    @Override
    public Object getNewValue() {
        return null;
    }
    
    @Override
    public DiffType getType() {
        return type;
    }
    
    public void setType(DiffType type) {
        this.type = type;
    }
    
    public void setOldValue(List<?> oldValue) {
        this.oldValue = oldValue;
    }
    
    public void setNewValue(List<?> newValue) {
        this.newValue = newValue;
    }
    
    public void addDiffs(List<Diff> diffs) {
        this.diffs = diffs;
    }
    
    public void addDiff(Diff diff) {
        this.diffs.add(diff);
    }
    
    class InnerIterator<E> implements Iterator<E> {
        
        private int cursor = 0;
        private List<E> duplicate;
        
        public InnerIterator(List<E> collections) {
            this.duplicate = collections;
        }
        
        @Override
        public void remove() {
            Iterator.super.remove();
        }
        
        @Override
        public boolean hasNext() {
            if (cursor < diffs.size()) {
                return true;
            }
            return false;
        }
        
        @Override
        public E next() {
            return duplicate.get(cursor++);
        }
    }
}
