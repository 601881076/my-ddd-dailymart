package com.yitan.dailymart.module.cart.domain.repository;

import com.yitan.dailymart.module.cart.domain.aggregate.ShoppingCart;
import com.yitan.dailymart.module.cart.domain.valueobject.CartId;
import com.yitan.dailymart.springboot.starter.ddd.repository.TrackedRepository;

public interface ShoppingCartRepository extends TrackedRepository<ShoppingCart, CartId> {
}
