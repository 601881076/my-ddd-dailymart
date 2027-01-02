/*
 * DailyMart
 */

package com.yitan.dailymart.module.cart.interfaces.controller;

import com.yitan.dailymart.module.cart.application.dto.ShoppingCartDetailDTO;
import com.yitan.dailymart.module.cart.application.service.ShoppingCartQueryService;
import com.yitan.dailymart.module.cart.interfaces.converter.CartConverter;
import com.yitan.dailymart.module.cart.interfaces.resp.ShoppingCartDetailResp;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * 购物车管理
 */
@RestController
@Tag(name = "CartController", description = "购物车API接口")
@RequiredArgsConstructor
public class CartController {
    private final ShoppingCartQueryService shoppingCartQueryService;
    private final CartConverter cartConverter;

    /**
     * 模拟获取购物车详细信息
     */
    @Operation(summary = "获取购物车详细信息")
    @GetMapping("/api/pd/cart/detail/{cartId}")
    public ShoppingCartDetailResp detail(@PathVariable("cartId") Long cartId) {
        ShoppingCartDetailDTO shoppingCartDetailDTO = shoppingCartQueryService.getShoppingCartDetail(cartId);
        return cartConverter.toResp(shoppingCartDetailDTO);
    }
}
