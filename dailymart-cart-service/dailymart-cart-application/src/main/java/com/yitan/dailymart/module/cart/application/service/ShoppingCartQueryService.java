package com.yitan.dailymart.module.cart.application.service;

import com.yitan.dailymart.module.cart.application.converter.ShoppingCartConverter;
import com.yitan.dailymart.module.cart.application.dto.ShoppingCartDetailDTO;
import com.yitan.dailymart.module.cart.domain.aggregate.ShoppingCart;
import com.yitan.dailymart.module.cart.domain.repository.ShoppingCartRepository;
import com.yitan.dailymart.module.cart.domain.valueobject.CartId;
import com.yitan.dailymart.springboot.starter.ddd.manager.UnitOfWork;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * 购物车查询服务
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ShoppingCartQueryService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final ShoppingCartConverter shoppingCartConverter;

    /**
     * 查询购物车详情
     *
     * @param cartId 购物车标识
     */
    public ShoppingCartDetailDTO getShoppingCartDetail(Long cartId) {
        try (UnitOfWork work = new UnitOfWork()) {
            ShoppingCart shoppingCart = shoppingCartRepository.find(new CartId(cartId), work);

            BigDecimal totalPrice = shoppingCart.getTotalAmountInCart();
            int totalItemsInCart = shoppingCart.getTotalItemsInCart();

            return ShoppingCartDetailDTO.builder()
                    .cartId(shoppingCart.getId().getValue())
                    .cartItemDtoS(shoppingCartConverter.fromDomainList(shoppingCart.getCartItems()))
                    .totalAmount(totalPrice)
                    .totalItems(totalItemsInCart)
                    .build();
        }

    }
}
