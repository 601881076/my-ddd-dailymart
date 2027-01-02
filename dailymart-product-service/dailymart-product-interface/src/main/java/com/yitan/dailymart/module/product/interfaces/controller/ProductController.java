/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.interfaces.controller;

import com.yitan.dailymart.module.product.application.dto.ProductDetailDTO;
import com.yitan.dailymart.module.product.application.service.ProductQueryService;
import com.yitan.dailymart.module.product.interfaces.converter.ProductRespConverter;
import com.yitan.dailymart.module.product.interfaces.resp.ProductResp;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Description 商品管理
 * Author
 * Date 2026/12/29
 * Version 1.0
 **/
@RestController
@Tag(name = "ProductController", description = "商品API接口")
@RequiredArgsConstructor
@Slf4j
public class ProductController {
    private final ProductQueryService productQueryService;
    private final ProductRespConverter productRespConverter;

    @Operation(summary = "查询商品详情")
    @Parameter(name = "spuId", description = "商品spuId")
    @GetMapping("/api/product/spu/{spuId}")
    public ProductResp getProductBySpuId(@PathVariable Long spuId) {
        ProductDetailDTO productBySpuId = productQueryService.getProductBySpuId(spuId);
        return productRespConverter.toResp(productBySpuId);
    }
}
