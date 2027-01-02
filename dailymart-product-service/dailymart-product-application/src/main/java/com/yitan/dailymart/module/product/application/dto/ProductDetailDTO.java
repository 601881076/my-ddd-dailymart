/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * Description
 * Author
 * Date 2026/12/31
 * Version 1.0
 **/
@Data
@Schema(description = "商品详细信息")
public class ProductDetailDTO {

    @Schema(description = "商品品牌信息")
    private ProductBrandDTO productBrand;

    @Schema(description = "商品Spu信息")
    private ProductSpuDTO productSpu;

    @Schema(description = "商品 SKU 信息")
    private List<ProductSkuDTO> productSkus;

    @Schema(description = "商品分类")
    private ProductCategoryDTO productCategory;
}
