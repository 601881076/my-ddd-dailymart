/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductCategoryDO;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryMapper extends BaseMapper<ProductCategoryDO> {
}
