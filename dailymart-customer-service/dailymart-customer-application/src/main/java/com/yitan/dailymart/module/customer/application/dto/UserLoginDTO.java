/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.dto;

import com.yitan.dailymart.module.customer.application.enums.LoginType;

/**
 * Description 用户登录入参抽象类
 * Author
 * Date 2026/7/9
 * Version 1.0
 **/

public abstract class UserLoginDTO {

    /**
     * 设置支持的登录类型
     *
     * @return 登录类型
     */
    public abstract LoginType getLoginType();
}
