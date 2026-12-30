/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.enums;

/**
 * Description 系统支持的登录类型
 * Author tanyi
 * Date 2026/7/9
 * Version 1.0
 **/
public enum LoginType {
    USERNAME_PASSWORD, PHONE_SMS, EMAIL_CODE;

    /**
     * 提供此方法是为了替换原始的 valueOf 方法,捕获参数异常,用户转换成自定义异常.
     *
     * @param loginTypeStr 登录类型
     * @return 登录类型
     */
    public static LoginType parseLoginType(String loginTypeStr) {
        try {
            return LoginType.valueOf(loginTypeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("不支持此登录方式: " + loginTypeStr);
        }
    }
}
