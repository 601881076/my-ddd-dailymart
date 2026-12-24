/*
 * DailyMart
 */

package com.dailymart.module.customer.domain.model.valueobject;

import io.swagger.v3.oas.annotations.media.Schema;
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

    @Schema(description = "积分值")
    private final int value;
}
