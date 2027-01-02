package com.yitan.dailymart.module.cart.infrastructure.dao.converter;

import com.yitan.dailymart.module.cart.domain.entity.CartItem;
import com.yitan.dailymart.module.cart.domain.valueobject.CartItemId;
import com.yitan.dailymart.module.cart.infrastructure.dao.entity.CartItemDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartItemConverter {

    @Mapping(target = "id", qualifiedByName = "mapCartItemId")
    CartItem fromData(CartItemDO cartItemDO);

    List<CartItem> fromDataList(List<CartItemDO> cartItemDoS);

    @Named("mapCartItemId")
    default CartItemId mapCartItemId(Long id) {
        return new CartItemId(id);
    }
}
