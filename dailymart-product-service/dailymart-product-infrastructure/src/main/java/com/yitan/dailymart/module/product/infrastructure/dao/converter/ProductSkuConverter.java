/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.dao.converter;

import com.yitan.dailymart.module.product.domain.entity.ProductSku;
import com.yitan.dailymart.module.product.domain.valueobject.SkuId;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductSkuDO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductSkuConverter {

    ProductSku fromData(ProductSkuDO data);

    List<ProductSku> fromDataList(List<ProductSkuDO> data);

    default SkuId mapId(Long id) {
        return id == null ? null : new SkuId(id);
    }
}
