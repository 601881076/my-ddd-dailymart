/*
 * DailyMart
 */

package com.yitan.dailymart.module.cart.interfaces.converter;

import com.yitan.dailymart.module.cart.application.dto.ShoppingCartDetailDTO;
import com.yitan.dailymart.module.cart.interfaces.resp.ShoppingCartDetailResp;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartConverter {

    ShoppingCartDetailResp toResp(ShoppingCartDetailDTO shoppingCartDetailDTO);
}
