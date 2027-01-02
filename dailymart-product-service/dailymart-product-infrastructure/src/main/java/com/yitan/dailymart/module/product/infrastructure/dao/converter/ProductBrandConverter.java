/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.dao.converter;

import com.yitan.dailymart.module.product.domain.valueobject.ProductBrand;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductBrandDO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductBrandConverter {

    ProductBrand fromData(ProductBrandDO data);
}
