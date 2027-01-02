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
package com.yitan.dailymart.module.cart.application.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 购物车详情，包含商品信息
 *
 * @author jam
 */
@Data
@Builder
public class ShoppingCartDetailDTO {

    /** 购物车 ID */
    private Long cartId;

    /** 购物车商品总数 */
    private Integer totalItems;

    /** 购物车商品总金额 */
    private BigDecimal totalAmount;

    /** 购物车项列表 */
    private List<CartItemDTO> cartItemDtoS;
}
