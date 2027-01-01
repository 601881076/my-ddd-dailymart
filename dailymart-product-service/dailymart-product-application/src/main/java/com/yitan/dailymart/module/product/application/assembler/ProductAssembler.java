package com.yitan.dailymart.module.product.application.assembler;

import com.yitan.dailymart.module.product.application.dto.ProductDetailDTO;
import com.yitan.dailymart.module.product.domain.aggregate.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * Description
 * Author tanyi
 * Date 2027/1/1
 * Version 1.0
 **/
@Mapper
public interface ProductAssembler {
    @Mappings({
            @Mapping(target = "productSpu.id", source = "productSpu.id.value"),
            @Mapping(target = "productSkus", source = "product.productSkus")
    })
    ProductDetailDTO fromDomain(Product product);

}
