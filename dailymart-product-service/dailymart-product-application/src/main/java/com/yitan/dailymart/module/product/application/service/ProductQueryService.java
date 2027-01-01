package com.yitan.dailymart.module.product.application.service;

import com.yitan.dailymart.module.product.application.dto.ProductDetailDTO;
import org.springframework.stereotype.Service;

/**
 * Description 商品查询服务
 * Author
 * Date 2026/12/31
 * Version 1.0
 **/
@Service
public class ProductQueryService {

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
