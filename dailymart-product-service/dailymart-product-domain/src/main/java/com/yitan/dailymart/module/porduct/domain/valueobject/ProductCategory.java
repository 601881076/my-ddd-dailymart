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

package com.yitan.dailymart.module.porduct.domain.valueobject;

import lombok.Data;

/**
 * Description:
 *  商品分类
 * @author Jam
 * @date 2023/8/23 11:06
 */
@Data
public class ProductCategory {
    
    /**分类名称**/
    private String categoryName;
    
    /**父级id**/
    private Long parentId;
    
    /**层级**/
    private Integer level;
    
    /**图标url**/
    private String iconUrl;
    
    /**排序**/
    private Integer displayOrder;
    
    /**状态 0：展示 1：隐藏**/
    private Integer status;
}
