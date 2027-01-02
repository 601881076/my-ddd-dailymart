/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.interfaces.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Description
 * Author
 * Date 2026/12/31
 * Version 1.0
 **/
@Data
@Schema(description = "商品SKU出参")
public class ProductSkuResp {

    @Schema(description = "商品Sku Id")
    private Long id;

    @Schema(description = "商品Spu Id")
    private Long productId;

    @Schema(description = "原始价格")
    private BigDecimal originPrice;

    @Schema(description = "折扣价格")
    private BigDecimal discountPrice;

    @Schema(description = "剩余库存")
    private Integer stockCount;

    @Schema(description = "锁定库存")
    private Integer lockStockCount;

    @Schema(description = "销售数量")
    private Integer saleStockCount;

    @Schema(description = "图片地址")
    private String picUrl;

    @Schema(description = "Sku详情")
    private String skuDetail;
}
