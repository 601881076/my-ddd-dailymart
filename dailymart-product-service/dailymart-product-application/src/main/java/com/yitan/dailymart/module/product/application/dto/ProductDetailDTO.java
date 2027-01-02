/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.application.dto;

import lombok.Data;

import java.util.List;

/**
 * 商品详细信息
 */
@Data
public class ProductDetailDTO {

    /** 商品品牌信息 */
    private ProductBrandDTO productBrand;

    /** 商品 SPU 信息 */
    private ProductSpuDTO productSpu;

    /** 商品 SKU 信息 */
    private List<ProductSkuDTO> productSkus;

    /** 商品分类 */
    private ProductCategoryDTO productCategory;
}
