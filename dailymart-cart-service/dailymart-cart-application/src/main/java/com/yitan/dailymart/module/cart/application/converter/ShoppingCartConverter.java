package com.yitan.dailymart.module.cart.application.converter;

import com.yitan.dailymart.module.cart.application.dto.CartItemDTO;
import com.yitan.dailymart.module.cart.domain.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ShoppingCartConverter {
    @Mapping(target = "id", source = "id.value")
    CartItemDTO fromDomain(CartItem cartItem);

    List<CartItemDTO> fromDomainList(List<CartItem> cartItems);
}
