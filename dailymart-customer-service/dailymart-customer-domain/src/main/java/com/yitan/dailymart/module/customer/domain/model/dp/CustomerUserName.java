/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.dp;

import cn.hutool.core.util.StrUtil;
import com.yitan.dailymart.springboot.starter.common.exception.BadCredentialsException;

import java.io.Serializable;

/**
 * Description 用户名称的值对象
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
public record CustomerUserName(String userName) implements Serializable {
    public CustomerUserName {
        if (StrUtil.isBlank(userName)) {
            throw new BadCredentialsException("用户名不能为空");
        } else if (StrUtil.length(userName) < 6) {
            throw new BadCredentialsException("用户名长度最少6位");
        }
    }
}
