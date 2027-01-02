/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.domain.repository;

import com.yitan.dailymart.module.product.domain.aggregate.Product;
import com.yitan.dailymart.module.product.domain.valueobject.ProductId;
import com.yitan.dailymart.springboot.starter.ddd.repository.Repository;

/**
 * Description
 * 商品仓储接口
 * Author tanyi
 * Date 2026/12/31
 * Version 1.0
 **/
public interface ProductRepository extends Repository<Product, ProductId> {

    /**
     * 根据 spuId 获取商品信息
     *
     * @param spuId spuId
     * @return 商品信息
     */
    Product getProductBySpuId(Long spuId);
}
