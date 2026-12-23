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

package com.yitan.dailymart.springboot.starter.ddd.util;


import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

import java.lang.reflect.Field;

public class ReflectionUtils {
    
    /**
     * Sets the value of the specified field in the given aggregate to the provided value.
     * The field is identified by its name. This method is intended to be used with objects
     * that implement the Aggregate interface.
     *
     * @param fieldName the name of the field to set
     * @param aggregate the aggregate object whose field should be set
     * @param value     the value to set the field to
     * @param <T>       the type of the aggregate
     * @param <ID>      the type of the identifier
     * @throws IllegalArgumentException if the field does not exist, cannot be accessed, or if inputs are invalid.
     */
    public static <T extends Aggregate<ID>, ID extends Identifier<?>> void writeField(
                                                                                      String fieldName, T aggregate, ID value) {
        
        if (fieldName == null || fieldName.isEmpty()) {
            throw new IllegalArgumentException("Field name cannot be null or empty");
        }
        if (aggregate == null) {
            throw new IllegalArgumentException("Aggregate cannot be null");
        }
        
        try {
            Field field = aggregate.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(aggregate, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new IllegalArgumentException("Error writing to field: " + fieldName, e);
        }
    }
    
}
