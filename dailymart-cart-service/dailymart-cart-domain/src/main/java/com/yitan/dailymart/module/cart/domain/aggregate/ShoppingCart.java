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
package com.yitan.dailymart.module.cart.domain.aggregate;

import com.yitan.dailymart.module.cart.domain.entity.CartItem;
import com.yitan.dailymart.module.cart.domain.valueobject.CartId;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

/**
 * 购物车聚合根
 *
 * @author jam
 * 公众号：JAVA日知录
 * @date 2023/9/26 11:03
 */
@Getter
@Builder
public class ShoppingCart implements Aggregate<CartId> {

    /**
     * 购物车id
     */
    private CartId id;

    // 包含用户的引用
    private Long customerId;

    /**
     * 购物车总金额
     */
    private BigDecimal totalPrice;

    /**
     * 购物车数量
     */
    private Integer count;

    /**
     * 购物车项
     */
    private List<CartItem> cartItems;

    @Override
    public CartId getId() {
        return id;
    }


    /**
     * 获取购物车中的总金额
     *
     * @return 购物车中的总金额
     */
    public BigDecimal getTotalAmountInCart() {
        totalPrice = cartItems.stream()
                .map(item -> item.getProductPrice().multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalPrice;
    }

    /**
     * 获取购物车总数量
     */
    public int getTotalItemsInCart() {
        count = cartItems.stream().mapToInt(CartItem::getQuantity).sum();
        return count;
    }
}
