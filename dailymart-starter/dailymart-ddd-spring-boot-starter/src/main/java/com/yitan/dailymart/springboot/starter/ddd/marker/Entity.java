/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.marker;

/**
 * Description 实体类的标识 TODO 设计意图???
 * Author tanyi
 * Date 2026/6/12
 * Version 1.0
 **/
public interface Entity<ID extends Identifier<?>> extends Identifiable<ID> {
}
