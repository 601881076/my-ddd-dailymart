/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.interfaces.converter;

import com.yitan.dailymart.module.product.application.dto.ProductDetailDTO;
import com.yitan.dailymart.module.product.interfaces.resp.ProductResp;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductRespConverter {
    ProductResp toResp(ProductDetailDTO productBySpuId);
}
