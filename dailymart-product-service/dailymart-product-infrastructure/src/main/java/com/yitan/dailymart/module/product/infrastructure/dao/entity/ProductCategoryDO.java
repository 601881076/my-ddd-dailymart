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

package com.yitan.dailymart.module.product.infrastructure.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yitan.dailymart.springboot.starter.datasource.entity.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * 商品分类
 * @author jam
 * 公众号：JAVA日知录
 * @date 2023/8/20 22:41
 */
@EqualsAndHashCode(callSuper = true)
@TableName("product_category")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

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
