/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.dao.converter;

import com.yitan.dailymart.module.product.domain.valueobject.ProductCategory;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductCategoryDO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductCategoryConverter {

    ProductCategory fromData(ProductCategoryDO data);
}
