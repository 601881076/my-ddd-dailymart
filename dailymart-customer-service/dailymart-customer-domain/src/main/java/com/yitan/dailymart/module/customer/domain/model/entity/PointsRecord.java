/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.entity;

import com.yitan.dailymart.module.customer.domain.model.valueobject.Points;
import com.yitan.dailymart.module.customer.domain.model.valueobject.RecordId;
import com.yitan.dailymart.module.customer.domain.model.valueobject.UserId;
import com.yitan.dailymart.springboot.starter.ddd.marker.Entity;
import lombok.Data;

import java.io.Serial;
import java.util.Date;

/**
 * Description 积分记录
 * Author tanyi
 * Date 2026/6/11
 * Version 1.0
 **/
@Data
public class PointsRecord implements Entity<RecordId> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 积分记录ID
     */
    private RecordId recordId;

    /**
     * 用户ID
     */
    private UserId userId;

    /**
     * 本次记录的积分值
     */
    private Points points;

    /**
     * 积分描述
     */
    private String description;

    /**
     * 日期
     */
    private Date date;

    @Override
    public RecordId getId() {
        return recordId;
    }
}
