package com.yitan.dailymart.module.cart.infrastructure.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.yitan.dailymart.module.cart.domain.aggregate.ShoppingCart;
import com.yitan.dailymart.module.cart.domain.entity.CartItem;
import com.yitan.dailymart.module.cart.domain.repository.ShoppingCartRepository;
import com.yitan.dailymart.module.cart.domain.valueobject.CartId;
import com.yitan.dailymart.module.cart.infrastructure.dao.converter.CartItemConverter;
import com.yitan.dailymart.module.cart.infrastructure.dao.entity.CartItemDO;
import com.yitan.dailymart.module.cart.infrastructure.dao.entity.ShoppingCartDO;
import com.yitan.dailymart.module.cart.infrastructure.dao.mapper.CartItemMapper;
import com.yitan.dailymart.module.cart.infrastructure.dao.mapper.ShoppingCartMapper;
import com.yitan.dailymart.springboot.starter.common.exception.BusinessException;
import com.yitan.dailymart.springboot.starter.ddd.diff.EntityDiff;
import com.yitan.dailymart.springboot.starter.ddd.manager.AggregateRepositorySupport;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Slf4j
public class ShoppingCartRepositoryImpl extends AggregateRepositorySupport<ShoppingCart, CartId> implements ShoppingCartRepository {

    @Resource
    private ShoppingCartMapper shoppingCartMapper;
    @Resource
    private CartItemMapper cartItemMapper;

    @Resource
    private CartItemConverter cartItemConverter;

    /**
     * 指定仓储管理的聚合类型。
     *
     */
    protected ShoppingCartRepositoryImpl() {
        super(ShoppingCart.class);
    }

    @Override
    protected void onInsert(ShoppingCart aggregate) {

    }

    @Override
    protected ShoppingCart onSelect(CartId cartId) {
        ShoppingCartDO shoppingCartDO = Optional.ofNullable(shoppingCartMapper.selectById(cartId.getValue())).orElseThrow(() -> new BusinessException("购物车不存在"));

        LambdaQueryWrapper<CartItemDO> wrapper = Wrappers.lambdaQuery(CartItemDO.class).eq(CartItemDO::getCartId, cartId.getValue());

        List<CartItemDO> cartItemDoS = cartItemMapper.selectList(wrapper);

        // DO -> domain
        List<CartItem> cartItems = cartItemConverter.fromDataList(cartItemDoS);

        return ShoppingCart.builder()
                .id(cartId)
                .customerId(shoppingCartDO.getUserId())
                .cartItems(cartItems)
                .build();
    }

    @Override
    protected void onUpdate(ShoppingCart aggregate, EntityDiff diff) {

    }

    @Override
    protected void onDelete(ShoppingCart aggregate) {

    }
}
