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
 * @author jam
 * 公众号：JAVA日知录
 * @date 2023/8/20 22:41
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("product_brand")
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class ProductBrandDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**品牌中文名称**/
    private String brandCnName;

    /**品牌英文名称**/
    private String brandEnName;

    /**品牌故事**/
    private String brandStory;

    /**品牌Logo**/
    private String logoUrl;

    /**品牌显示顺序**/
    private Integer displayOrder;

}
