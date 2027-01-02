/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.application.service;

import com.yitan.dailymart.module.product.application.converter.ProductAssembler;
import com.yitan.dailymart.module.product.domain.aggregate.Product;
import com.yitan.dailymart.module.product.domain.repository.ProductRepository;
import com.yitan.dailymart.module.product.application.dto.ProductDetailDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Description 商品查询服务
 * Author
 * Date 2026/12/31
 * Version 1.0
 **/
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductQueryService {
    private final ProductRepository productRepository;
    private final ProductAssembler productAssembler;

    /**
     * 根据 spuId 查询商品信息
     * @param spuId
     * @return
     */
    public ProductDetailDTO getProductBySpuId(Long spuId) {
        Product product = productRepository.getProductBySpuId(spuId);
        return productAssembler.fromDomain(product);
    }
}
