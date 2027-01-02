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
 * 商品分类
 */
@Data
public class ProductCategoryDTO {

    /** 分类名称 */
    private String categoryName;

    /** 父级分类 ID */
    private Long parentId;

    /** 层级 */
    private Integer level;

    /** 图标 URL */
    private String iconUrl;

    /** 排序 */
    private Integer displayOrder;

}
