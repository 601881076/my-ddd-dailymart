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

package com.yitan.dailymart.module.cart.infrastructure.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yitan.dailymart.springboot.starter.datasource.entity.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * 购物车明细项
 * 公众号：JAVA日知录
 * @author jam
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("cart_item")
public class CartItemDO extends BaseDO {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * c 端用户 id
     */
    private Long cartId;
    
    /**
     * 商品 sku id
     */
    private Long skuId;
    
    /**
     * 商品 sku id
     */
    private Long spuId;
    
    /**
     * 加购物车数量
     */
    private Integer quantity;
    
    /**
     * 金额
     **/
    private BigDecimal productPrice;
    
    /**
     * 选中状态
     */
    private Integer checkedFlag;
}
