/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.valueobject;

import lombok.Data;

import java.io.Serializable;

/**
 * Description 积分值对象
 * Author tanyi
 * Date 2026/6/11
 * Version 1.0
 **/
@Data
public class Points implements Serializable {

    /**
     * 积分值
     */
    private final int value;
}
