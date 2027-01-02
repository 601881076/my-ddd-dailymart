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
package com.yitan.dailymart.module.cart.interfaces.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "购物车项")
public class CartItemResp {

    private Long id;

    @Schema(description = "购物车ID")
    private Long cartId;

    @Schema(description = "商品 sku id")
    private Long skuId;

    @Schema(description = "商品 spu id")
    private Long spuId;

    @Schema(description = "购物车数量")
    private Integer quantity;

    @Schema(description = "商品金额")
    private BigDecimal productPrice;

}
