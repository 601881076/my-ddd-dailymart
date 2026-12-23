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

import java.util.HashMap;
import java.util.Map;

/**
 * 保存实体快照与当前对象的比较结果，按字段名记录差异，并单独维护实体的修改标记。
 */
public class EntityDiff {
    
    /**
     * 表示无差异的共享实例。该实例可变，调用方应将其视为只读对象。
     */
    public static final EntityDiff EMPTY = new EntityDiff();
    
    /**
     * 实体修改标记。{@code DiffUtils.diff} 比较完所有字段后，根据是否存在字段差异设置此标记。
     */
    private boolean isSelfModified;
    
    /**
     * 以实体字段名为键，保存普通字段的值变化（{@link SingleDiff}）或列表元素的增删改（{@link ListDiff}）。
     */
    private final Map<String, Diff> diffByFieldName = new HashMap<>();
    
    /**
     * 判断比较结果是否为空。当前实现尚未检查字段差异，调用方可用 {@code getDiffs().isEmpty()} 判断。
     *
     * @return 当前固定返回 {@code false}
     */
    public boolean isEmpty() {
        return false;
    }
    
    /**
     * 读取实体的修改标记。直接增删字段差异不会自动更新此标记。
     *
     * @return 实体被标记为已修改时返回 {@code true}
     */
    public boolean isSelfModified() {
        return isSelfModified;
    }
    
    /**
     * 按实体字段名查找对应的差异。
     *
     * @param fieldName 实体中声明的字段名
     * @return 该字段的差异，未记录差异时返回 {@code null}
     */
    public Diff getDiff(String fieldName) {
        return diffByFieldName.get(fieldName);
    }
    
    /**
     * 设置实体的修改标记，保留已记录的字段差异。
     *
     * @param selfModified {@code true} 表示实体已修改，{@code false} 表示未修改
     */
    public void setSelfModified(boolean selfModified) {
        isSelfModified = selfModified;
    }
    
    /**
     * 记录字段差异，同一字段重复写入时覆盖原有记录。
     *
     * @param fieldName 实体中声明的字段名
     * @param diff 该字段的值变化或列表元素差异
     */
    public void addDiff(String fieldName, Diff diff) {
        this.diffByFieldName.put(fieldName, diff);
    }
    
    /**
     * 获取全部字段差异。
     *
     * @return 内部可变映射，修改返回值会直接改变当前实例的差异记录
     */
    public Map<String, Diff> getDiffs() {
        return diffByFieldName;
    }
    
}
