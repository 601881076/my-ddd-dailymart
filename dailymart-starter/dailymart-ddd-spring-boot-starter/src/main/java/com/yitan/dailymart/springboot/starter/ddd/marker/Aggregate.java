/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.marker;

/**
 * Description
 * 聚合根的接口
 * Author tanyi
 * Date 2026/6/15
 * Version 1.0
 **/
public interface Aggregate<Id extends Identifier<?>> extends Entity<Id> {
}
