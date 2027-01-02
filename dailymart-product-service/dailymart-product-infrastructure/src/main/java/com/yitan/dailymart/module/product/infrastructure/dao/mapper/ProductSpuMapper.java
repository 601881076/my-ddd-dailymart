/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductSpuDO;
import org.springframework.stereotype.Repository;

/**
 * 商品 SPU mapper
 */
@Repository
public interface ProductSpuMapper extends BaseMapper<ProductSpuDO> {
}
