/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.marker;

import java.io.Serializable;

/**
 * Description TODO 设计意图???
 * Author tanyi
 * Date 2026/6/12
 * Version 1.0
 **/
public interface Identifiable<ID extends Identifier<?>> extends Serializable {
    /**
     * 获取ID
     * @return ID
     */
    ID getId();
}
