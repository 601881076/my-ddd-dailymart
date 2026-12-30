/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.dp;

import cn.hutool.core.lang.Validator;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import com.yitan.dailymart.springboot.starter.common.exception.BadCredentialsException;

import java.io.Serializable;

/**
 * Description 用户邮箱的值对象
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
public record CustomerUserEmail(String email) implements Serializable {

    public CustomerUserEmail {
        if (StrUtil.isBlank(email)) {
            throw new BadCredentialsException("用户邮箱不能为空");
        } else if (!ReUtil.isMatch(Validator.EMAIL, email)) {
            throw new BadCredentialsException("邮箱格式不正确");
        }
    }
}
