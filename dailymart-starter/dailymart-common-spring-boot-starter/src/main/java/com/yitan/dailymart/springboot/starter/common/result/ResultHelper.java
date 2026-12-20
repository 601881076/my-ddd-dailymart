package com.yitan.dailymart.springboot.starter.common.result;

import com.yitan.dailymart.springboot.starter.common.exception.AbstractException;
import com.yitan.dailymart.springboot.starter.common.exception.ErrorCode;

/**
 * Description 统一返回助手
 * Author
 * Date 2026/12/16
 * Version 1.0
 **/
public class ResultHelper {

    public static <T> Result<T> success(T data) {
        return new Result<T>()
                .setCode(Result.SUCCESS_CODE)
                .setData(data)
                .setTimestamp(System.currentTimeMillis());

    }

    public static <T> Result<T> fail(String message) {
        return new Result<T>()
                .setCode(ErrorCode.SERVICE_ERROR.getCode())
                .setMessage(message)
                .setTimestamp(System.currentTimeMillis());

    }

    public static <T> Result<T> fail(AbstractException e) {
        return new Result<T>()
                .setCode(e.getCode())
                .setMessage(e.getMessage())
                .setTimestamp(System.currentTimeMillis());

    }

    public static <T> Result<T> fail(ErrorCode errorCode, String message) {
        return new Result<T>()
                .setCode(errorCode.getCode())
                .setMessage(message)
                .setTimestamp(System.currentTimeMillis());
    }

    public static <T> Result<T> fail() {
        return new Result<T>()
                .setCode(ErrorCode.SERVICE_ERROR.getCode())
                .setMessage(ErrorCode.SERVICE_ERROR.getMessage())
                .setTimestamp(System.currentTimeMillis());
    }
}
