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

package com.yitan.dailymart.module.porduct.domain.entity;

import com.jianzh5.dailymart.module.product.domain.valueobject.ProductId;
import com.jianzh5.dailymart.springboot.starter.ddd.marker.Entity;
import lombok.Data;

/**
 * Description:
 * 商品Spu实体
 * @author Jam
 * @date 2023/8/23 11:07
 */
@Data
public class ProductSpu implements Entity<ProductId> {
    
    private ProductId id;
    
    /**
     * 商品类型id
     */
    private Long categoryId;
    
    /**
     * 商品品牌id
     */
    private Long brandId;
    
    /**
     * 商品名称
     */
    private String productName;
    
    /** 商品名称 */
    private String productModel;
    
    /** 商品详情 */
    private String productDetail;
    
    /**
     * 商品主图
     */
    private String picUrl;
    
    /**
     * 单位
     */
    private String unit;
    
    /**
     * 发布状态 0：发布 1：未发布
     */
    private Integer saleStatus;
    
    /**
     * 推荐状态 0：推荐 1：非推荐
     */
    private Integer recommendStatus;
}
