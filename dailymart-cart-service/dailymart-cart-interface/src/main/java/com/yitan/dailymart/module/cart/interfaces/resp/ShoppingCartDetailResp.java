/*
 * DailyMart
 */

package com.yitan.dailymart.module.cart.interfaces.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "购物车详情")
public class ShoppingCartDetailResp {
    @Schema(description = "购物车id")
    private Long cartId;

    @Schema(description = "购物车商品总数")
    private Integer totalItems;

    @Schema(description = "购物车商品总金额")
    private BigDecimal totalAmount;

    @Schema(description = "购物车项")
    private List<CartItemResp> cartItemDtoS;
}
