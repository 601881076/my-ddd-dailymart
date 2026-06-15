package com.dailymart.module.customer.domain.model.dp;


import cn.hutool.core.util.PhoneUtil;
import cn.hutool.core.util.StrUtil;
import com.yitan.dailymart.springboot.starter.common.exception.BadCredentialsException;

import java.io.Serializable;

/**
 * Description 用户手机号值对象
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
public record CustomerUserPhone(String phoneNumber) implements Serializable {
    public CustomerUserPhone {
        if (StrUtil.isBlank(phoneNumber)) {
            throw new BadCredentialsException("手机号不能为空");
        } else if (!PhoneUtil.isMobile(phoneNumber)) {
            throw new BadCredentialsException("手机号格式不正确");
        }
    }
}
