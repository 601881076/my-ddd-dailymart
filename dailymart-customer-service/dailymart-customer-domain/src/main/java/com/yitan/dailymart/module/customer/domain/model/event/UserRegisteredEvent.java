/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.event;

import com.yitan.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.yitan.dailymart.springboot.starter.ddd.event.LocalDomainEvent;
import lombok.Getter;

import java.io.Serial;

/**
 * 用户注册发布事件
 */
public class UserRegisteredEvent extends LocalDomainEvent<CustomerUser> {

    @Serial
    private static final long serialVersionUID = -913852622150439450L;

    public UserRegisteredEvent(CustomerUser customerUser) {
        super(customerUser);
    }
}
