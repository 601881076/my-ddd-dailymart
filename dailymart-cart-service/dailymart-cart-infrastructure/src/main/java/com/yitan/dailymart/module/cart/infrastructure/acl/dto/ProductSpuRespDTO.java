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

package com.yitan.dailymart.module.cart.infrastructure.acl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author jam
 */
@Data
@Schema(description = "商品Spu出参")
public class ProductSpuRespDTO {

    @Schema(description = "商品Spu Id")
    private Long id;

    @Schema(description = "商品类型id")
    private Long categoryId;

    @Schema(description = "商品品牌id")
    private Long brandId;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "商品型号")
    private String productModel;

    @Schema(description = "商品详情")
    private String productDetail;

    @Schema(description = "商品主图")
    private String picUrl;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "发布状态 0：发布 1：未发布")
    private Integer saleStatus;

    @Schema(description = "推荐状态 0：推荐 1：非推荐")
    private Integer recommendStatus;
}
