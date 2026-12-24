/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.common.exception;

import java.io.Serial;

/**
 * Description 错误的凭据
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
public class BadCredentialsException extends ClientException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a <code>BadCredentialsException</code> with the specified message.
     *
     * @param message the detail message.
     */
    public BadCredentialsException(String message) {
        super(message);
    }

    /**
     * 错误凭证异常
     *
     * @param message   异常信息
     * @param throwable 异常对象
     */
    public BadCredentialsException(String message, Throwable throwable) {
        super(ErrorCode.BAD_CREDENTIALS_EXPIRED, message, throwable);
    }
}
