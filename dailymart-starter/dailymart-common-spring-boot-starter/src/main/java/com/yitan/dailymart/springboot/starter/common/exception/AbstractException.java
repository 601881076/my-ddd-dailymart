package com.yitan.dailymart.springboot.starter.common.exception;

import lombok.Getter;

import java.io.Serial;
import java.util.Optional;

/**
 * Description 所有异常的父类
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
@Getter
public abstract class AbstractException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String code;
    private final String message;

    public AbstractException(ErrorCode errorCode, String message, Throwable throwable) {
        this(
                errorCode.getCode(),
                Optional.ofNullable(message).orElse(errorCode.getMessage()),
                throwable
        );
    }

    public AbstractException(String code, String message, Throwable throwable) {
        super(message, throwable);
        this.code = code;
        this.message = message;
    }
}
