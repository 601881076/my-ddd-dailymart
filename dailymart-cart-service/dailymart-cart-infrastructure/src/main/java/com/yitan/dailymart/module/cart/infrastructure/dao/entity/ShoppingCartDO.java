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
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 商品 SPU
 * 公众号：JAVA日知录
 * @author jam
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("shopping_cart")
public class ShoppingCartDO extends BaseDO {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * c 端用户 id
     */
    private Long userId;
    
}
