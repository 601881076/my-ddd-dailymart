/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.common.exception;

import java.io.Serial;

/**
 * Description 客户端异常
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
public class ClientException extends AbstractException {

    @Serial
    private static final long serialVersionUID = 1L;

    public ClientException(String message) {
        this(ErrorCode.CLIENT_ERROR, message, null);
    }

    public ClientException(ErrorCode errorCode) {
        this(errorCode, errorCode.getMessage(), null);
    }

    public ClientException(ErrorCode errorCode, String message) {
        this(errorCode, message, null);
    }

    public ClientException(ErrorCode errorCode, String message, Throwable throwable) {
        super(errorCode, message, throwable);
    }
}
