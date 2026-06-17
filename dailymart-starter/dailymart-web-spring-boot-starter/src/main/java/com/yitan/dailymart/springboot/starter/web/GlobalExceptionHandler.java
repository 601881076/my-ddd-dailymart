package com.yitan.dailymart.springboot.starter.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Description 全局异常处理器
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 处理参数验证异常
    // @SneakyThrows
    // @ExceptionHandler(value = {MethodArgumentNotValidException.class, BindException.class, ValidationException.class})
    // public Result<Void> handleValidException(HttpServletRequest request, Exception e) {
    //     String exceptionStr = "参数校验异常";
    //     if (e instanceof MethodArgumentNotValidException ex) {
    //         BindingResult bindingResult = ex.getBindingResult();
    //         FieldError firstFieldError = CollectionUtil.getFirst(bindingResult.getFieldErrors());
    //
    //         exceptionStr = Optional.ofNullable(firstFieldError)
    //                 .map(FieldError::getDefaultMessage)
    //                 .orElse(StrUtil.EMPTY);
    //
    //     } else if (e instanceof ConstraintViolationException) {
    //         ConstraintViolationException ex = (ConstraintViolationException) e;
    //
    //         ConstraintViolation<?> firstConstraintViolation = CollectionUtil.getFirst(ex.getConstraintViolations());
    //
    //         exceptionStr = Optional.ofNullable(firstConstraintViolation)
    //                 .map(ConstraintViolation::getMessage)
    //                 .orElse(StrUtil.EMPTY);
    //
    //     } else if (e instanceof BindException) {
    //         BindException ex = (BindException) e;
    //         ObjectError firstObjectError = CollectionUtil.getFirst(ex.getAllErrors());
    //
    //         exceptionStr = Optional.ofNullable(firstObjectError)
    //                 .map(ObjectError::getDefaultMessage)
    //                 .orElse(StrUtil.EMPTY);
    //     }
    //
    //     log.error("[{}] {} [ex] {}", request.getMethod(), getUrl(request), exceptionStr);
    //     return ResultFactory.fail(ErrorCode.CLIENT_ERROR, exceptionStr);
    // }

    // 处理自定义异常
    // @ExceptionHandler(value = {AbstractException.class})
    // @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    // public Result<Void> handleAbstractException(HttpServletRequest request, AbstractException ex) {
    //     String requestUrl = getUrl(request);
    //     log.error("[{}] {} [ex] {}", request.getMethod(), requestUrl, ex.toString());
    //     if (ex.getCause() != null) {
    //         log.error("[{}] {} [ex] {}", request.getMethod(), requestUrl, ex, ex.getCause());
    //     }
    //     return ResultFactory.fail(ex);
    // }

    // 兜底处理
    // @ExceptionHandler(value = Throwable.class)
    // public Result<Void> handleThrowable(HttpServletRequest request, Throwable throwable) {
    //     log.error("[{}] {} ", request.getMethod(), getUrl(request), throwable);
    //     return ResultFactory.fail(ErrorCode.SERVICE_ERROR, "系统异常，请联系管理员!");
    // }
    //
    // private String getUrl(HttpServletRequest request) {
    //     if (StrUtil.isEmpty(request.getQueryString())) {
    //         return request.getRequestURL().toString();
    //     }
    //     return request.getRequestURL().toString() + "?" + request.getQueryString();
    // }
}
