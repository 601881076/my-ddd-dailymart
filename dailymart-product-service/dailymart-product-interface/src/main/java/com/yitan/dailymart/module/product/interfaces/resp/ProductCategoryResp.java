/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.interfaces.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Description
 * Author
 * Date 2026/12/31
 * Version 1.0
 **/
@Data
@Schema(description = "商品分类")
public class ProductCategoryResp {

    @Schema(description = "分类名称")
    private String categoryName;

    @Schema(description = "父级id")
    private Long parentId;

    @Schema(description = "层级")
    private Integer level;

    @Schema(description = "图标URL")
    private String iconUrl;

    @Schema(description = "排序")
    private Integer displayOrder;

}
