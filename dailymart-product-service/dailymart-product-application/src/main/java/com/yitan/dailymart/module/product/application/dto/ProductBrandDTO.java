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

package com.yitan.dailymart.module.product.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 商品品牌
 */
@Data
@Schema(description = "商品品牌")
public class ProductBrandDTO {
    
    @Schema(description = "品牌中文名称")
    private String brandCnName;
    
    @Schema(description = "品牌英文名称")
    private String brandEnName;
    
    @Schema(description = "品牌故事")
    private String brandStory;
    
    @Schema(description = "品牌Logo地址")
    private String logoUrl;
    
    @Schema(description = "品牌显示顺序")
    private Integer displayOrder;
}
