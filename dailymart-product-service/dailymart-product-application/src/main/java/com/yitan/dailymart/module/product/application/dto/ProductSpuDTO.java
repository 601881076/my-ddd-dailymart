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

package com.yitan.dailymart.module.product.application.dto;

import lombok.Data;

/**
 * 商品 SPU 信息
 */
@Data
public class ProductSpuDTO {

    /** 商品 SPU ID */
    private Long id;

    /** 商品分类 ID */
    private Long categoryId;

    /** 商品品牌 ID */
    private Long brandId;

    /** 商品名称 */
    private String productName;

    /** 商品型号 */
    private String productModel;

    /** 商品详情 */
    private String productDetail;

    /** 商品主图 */
    private String picUrl;

    /** 计量单位 */
    private String unit;

    /** 发布状态，0：发布，1：未发布 */
    private Integer saleStatus;

    /** 推荐状态，0：推荐，1：非推荐 */
    private Integer recommendStatus;
}
