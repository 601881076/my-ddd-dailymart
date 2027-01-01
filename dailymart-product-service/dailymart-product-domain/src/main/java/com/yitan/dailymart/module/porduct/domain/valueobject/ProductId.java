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

package com.yitan.dailymart.module.porduct.domain.valueobject;


import com.google.common.base.Objects;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

import java.io.Serial;

/**
 *
 */
public class ProductId implements Identifier<Long> {
    
    @Serial
    private static final long serialVersionUID = -1860472005565296644L;
    private final Long id;
    
    public ProductId(Long id) {
        this.id = id;
    }
    
    @Override
    public Long getValue() {
        return id;
    }
    
    @Override
    public String toString() {
        return id.toString();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ProductId productId))
            return false;
        return Objects.equal(id, productId.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
