package com.yitan.dailymart.module.cart.infrastructure.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yitan.dailymart.module.cart.infrastructure.dao.entity.CartItemDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CartItemMapper extends BaseMapper<CartItemDO> {
}
