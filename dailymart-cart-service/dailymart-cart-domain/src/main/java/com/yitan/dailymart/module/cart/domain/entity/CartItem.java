/*
 * DailyMart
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
package com.yitan.dailymart.module.cart.domain.entity;

import com.yitan.dailymart.module.cart.domain.valueobject.CartItemId;
import com.yitan.dailymart.springboot.starter.ddd.marker.Entity;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * @author jam
 * 公众号：JAVA日知录
 * @date 2023/9/27 08:50
 */
@Data
@Builder
public class CartItem implements Entity<CartItemId> {

    @Serial
    private static final long serialVersionUID = 4623676226641232148L;

    private CartItemId id;

    /**
     * 购物车 id
     */
    private Long cartId;

    /**
     * 商品spu id
     */
    private Long spuId;

    /**
     * 商品 sku id
     */
    private Long skuId;

    /**
     * 加购物车数量
     */
    private Integer quantity;

    /**
     * 商品价格
     */
    private BigDecimal productPrice;

    /**
     * 选中状态 0 未选中  1选中
     */
    private Integer checkedFlag;

}
