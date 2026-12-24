/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.common.exception;

/**
 * 第三方服务异常
 */
public class RemoteException extends AbstractException {

    public RemoteException(String message) {
        this(ErrorCode.CLIENT_ERROR, message, null);
    }

    public RemoteException(ErrorCode errorCode) {
        this(errorCode, errorCode.getMessage(), null);
    }

    public RemoteException(ErrorCode errorCode, String message) {
        this(errorCode, message, null);
    }

    public RemoteException(ErrorCode errorCode, String message, Throwable throwable) {
        super(errorCode, message, throwable);
    }
}
