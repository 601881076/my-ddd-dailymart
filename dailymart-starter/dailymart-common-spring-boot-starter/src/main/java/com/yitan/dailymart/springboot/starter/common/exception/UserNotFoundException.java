/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.common.exception;

/**
 * Description 用户不存在异常
 * Author
 * Date 2026/12/16
 * Version 1.0
 **/
public class UserNotFoundException extends ClientException {

    public UserNotFoundException() {
        super(ErrorCode.USER_NOT_FOUND);
    }
}
