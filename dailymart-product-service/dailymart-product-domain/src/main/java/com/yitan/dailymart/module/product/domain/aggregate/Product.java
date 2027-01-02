/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.domain.aggregate;

import com.yitan.dailymart.module.product.domain.entity.ProductSku;
import com.yitan.dailymart.module.product.domain.entity.ProductSpu;
import com.yitan.dailymart.module.product.domain.valueobject.ProductBrand;
import com.yitan.dailymart.module.product.domain.valueobject.ProductCategory;
import com.yitan.dailymart.module.product.domain.valueobject.ProductId;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.util.List;

/**
 * Description
 * 商品聚合
 * Author
 * Date 2026/12/31
 * Version 1.0
 **/
@Data
@Builder
public class Product implements Aggregate<ProductId> {

    @Serial
    private static final long serialVersionUID = 6262606567316249317L;

    private ProductId id;

    /**
     * 品牌
     */
    private ProductBrand productBrand;

    /**
     * Spu
     */
    private ProductSpu productSpu;

    /**
     * Sku
     */
    private List<ProductSku> productSkus;

    /**
     * 分类
     */
    private ProductCategory productCategory;
}
