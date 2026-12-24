/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.common.result;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * Description 统一返回对象
 * Author
 * Date 2026/12/16
 * Version 1.0
 **/
@Data
@Accessors(chain = true)
public class Result<T> {

    public static final String SUCCESS_CODE = "OK";
    public static final String SUCCESS_MESSAGE = "操作成功";

    private String code;

    private String message;

    private T data;

    private long timestamp;

}
