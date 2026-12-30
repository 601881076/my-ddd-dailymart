/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.valueobject;

import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

import java.io.Serial;
import java.util.Objects;

/**
 * Description 用户ID
 * Author
 * Date 2026/6/12
 * Version 1.0
 **/

public class UserId implements Identifier<Long> {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Long id;

    public UserId(Long id) {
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
        if (o == null || getClass() != o.getClass())
            return false;
        UserId userId = (UserId) o;
        return Objects.equals(id, userId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id.toString();
    }
}
