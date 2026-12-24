/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.marker;

import java.io.Serializable;

/**
 * Description:
 * ID 类型的标记类.
 * Author tanyi
 * Date 2026/6/11
 * Version 1.0
 **/
public interface Identifier<T> extends Serializable {

    /**
     * 获取 ID 值
     * @return  ID
     */
    T getValue();
}
