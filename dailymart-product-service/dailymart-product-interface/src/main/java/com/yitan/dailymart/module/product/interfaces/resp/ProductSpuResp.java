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
@Schema(description = "商品Spu出参")
public class ProductSpuResp {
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
