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

package com.yitan.dailymart.module.product.domain.entity;

import com.yitan.dailymart.module.product.domain.valueobject.SkuId;
import com.yitan.dailymart.springboot.starter.ddd.marker.Entity;
import lombok.Data;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * Description:
 * Sku 实体需要实现
 * @author Jam
 * @date 2023/8/23 11:07
 */
@Data
public class ProductSku implements Entity<SkuId> {
    
    @Serial
    private static final long serialVersionUID = -1236756395125754889L;
    
    private SkuId id;
    
    /** 商品id */
    private Long productId;
    
    /**原始价格 */
    private BigDecimal originPrice;
    
    /**折扣价格**/
    private BigDecimal discountPrice;
    
    /** 剩余库存 */
    private Integer stockCount;
    /**
     * 锁定库存
     */
    private Integer lockStockCount;
    
    /**销售数量**/
    private Integer saleStockCount;
    
    /**图片 */
    private String picUrl;
    
    /**详情**/
    private String skuDetail;
    
}
