/*
 * DailyMart
 */

package com.yitan.dailymart.module.cart.infrastructure.acl;

import com.yitan.dailymart.module.cart.infrastructure.acl.dto.ProductRespDTO;
import com.yitan.dailymart.springboot.starter.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Description
 * 远程调用
 * Author tanyi
 * Date 2026/12/29
 * Version 1.0
 **/
@FeignClient(name = "product-service")
public interface ProductRemoteFacade {

    @GetMapping("/api/product/sku2/{skuId}")
    Result<ProductRespDTO> getProductBySkuId(@PathVariable("skuId") Long skuId);

}
