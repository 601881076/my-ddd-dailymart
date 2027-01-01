package com.yitan.dailymart.module.product.infrastructure.repository;

import com.yitan.dailymart.module.product.domain.aggregate.Product;
import com.yitan.dailymart.module.product.domain.repository.ProductRepository;
import org.springframework.stereotype.Repository;

/**
 * Description
 * 商品领域仓储实现类
 * Author
 * Date 2027/1/1
 * Version 1.0
 **/
@Repository
public class ProductRepositoryImpl implements ProductRepository {
    /**
     * 根据 spuId 获取商品信息
     *
     * @param spuId spuId
     * @return 商品信息
     */
    @Override
    public Product getProductBySpuId(Long spuId) {
        return null;
    }
}
