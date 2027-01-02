package com.yitan.dailymart.module.cart.domain.valueobject;

import com.google.common.base.Objects;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

/**
 * 购物车 ID
 */
public class CartId implements Identifier<Long> {

    private final Long id;

    public CartId(Long id) {
        this.id = id;
    }

    @Override
    public Long getValue() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof CartId cartId))
            return false;
        return Objects.equal(id, cartId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
