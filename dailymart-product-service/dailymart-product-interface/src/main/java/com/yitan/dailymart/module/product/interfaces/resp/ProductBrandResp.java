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
@Schema(description = "商品品牌")
public class ProductBrandResp {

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
