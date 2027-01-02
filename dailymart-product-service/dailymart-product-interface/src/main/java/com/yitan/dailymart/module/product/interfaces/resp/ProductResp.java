/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.interfaces.resp;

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
public class ProductResp {

    @Schema(description = "商品品牌信息")
    private ProductBrandResp productBrand;

    @Schema(description = "商品Spu信息")
    private ProductSpuResp productSpu;

    @Schema(description = "商品 SKU 信息")
    private List<ProductSkuResp> productSkus;

    @Schema(description = "商品分类")
    private ProductCategoryResp productCategory;
}
