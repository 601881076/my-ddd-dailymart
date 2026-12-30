/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.provider;

import com.yitan.dailymart.module.customer.application.dto.UserLoginDTO;
import com.yitan.dailymart.module.customer.application.enums.LoginType;
import com.yitan.dailymart.module.customer.application.resp.UserLoginResp;

/**
 * Description 抽象登录接口
 * Author tanyi
 * Date 2026/7/9
 * Version 1.0
 **/
public interface LoginProvider {

    /**
     * 登录
     *
     * @param userLoginDTO 登录入参
     * @return 登录响应
     */
    UserLoginResp login(UserLoginDTO userLoginDTO);

    /**
     * 判定子类支持的登录类型
     *
     * @param loginType 登录类型
     * @return true-支持; false-不支持;
     */
    boolean supports(LoginType loginType);
}
