/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.dao.converter;

import com.yitan.dailymart.module.product.domain.entity.ProductSpu;
import com.yitan.dailymart.module.product.domain.valueobject.ProductId;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductSpuDO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductSpuConverter {

    ProductSpu fromData(ProductSpuDO data);

    default ProductId mapId(Long id) {
        return id == null ? null : new ProductId(id);
    }
}
