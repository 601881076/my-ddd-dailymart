/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.application.converter;

import com.yitan.dailymart.module.product.application.dto.ProductDetailDTO;
import com.yitan.dailymart.module.product.application.dto.ProductSkuDTO;
import com.yitan.dailymart.module.product.domain.aggregate.Product;
import com.yitan.dailymart.module.product.domain.entity.ProductSku;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Description
 * Author tanyi
 * Date 2027/1/1
 * Version 1.0
 **/
@Mapper(componentModel = "spring")
public interface ProductAssembler {
    @Mapping(target = "productSpu.id", source = "productSpu.id.value")
    ProductDetailDTO fromDomain(Product product);

    @Mapping(target = "id", source = "id.value")
    ProductSkuDTO toSkuDTO(ProductSku sku);
}
