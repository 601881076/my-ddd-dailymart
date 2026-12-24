/*
 * DailyMart
 */

package com.dailymart.module.customer.domain.model.aggregate;

import com.dailymart.module.customer.domain.model.dp.CustomerUserEmail;
import com.dailymart.module.customer.domain.model.dp.CustomerUserName;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPassword;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPhone;
import com.dailymart.module.customer.domain.model.entity.DeliveryAddress;
import com.dailymart.module.customer.domain.model.entity.PointsRecord;
import com.dailymart.module.customer.domain.model.valueobject.Points;
import com.dailymart.module.customer.domain.model.valueobject.UserId;
import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Description 用户聚合对象
 * Author   tanyi
 * Date 2026/3/10
 * Version 1.0
 **/
@Data
@Builder
public class CustomerUser implements Aggregate<UserId> {

    @Schema(description = "用户ID")
    private UserId id;

    @Schema(description = "用户名称")
    private CustomerUserName userName;

    @Schema(description = "用户密码")
    private CustomerUserPassword password;

    @Schema(description = "用户邮箱")
    private CustomerUserEmail email;

    @Schema(description = "用户手机号")
    private CustomerUserPhone phone;

    @Schema(description = "用户积分")
    private Points points;

    @Schema(description = "用户默认地址")
    private DeliveryAddress deliveryAddress;

    @Schema(description = "收货列表")
    private List<DeliveryAddress> deliveryAddresses;

    @Schema(description = "用户积分记录")
    private List<PointsRecord> pointsRecords;

    /**
     * 给用户添加积分
     *
     * @param additionalPoints 添加的积分
     * @param description      描述
     */
    public void addPoints(int additionalPoints, String description) {
        // 初始化积分
        if (this.points == null) {
            this.points = new Points(0);
        }

        // 积分增加
        int newValue = this.points.getValue() + additionalPoints;
        this.points = new Points(newValue);

        // 添加积分记录
        PointsRecord pointsRecord = new PointsRecord();
        pointsRecord.setPoints(new Points(additionalPoints));
        pointsRecord.setDescription(description);
        pointsRecord.setDate(new Date());

        if (this.pointsRecords == null) {
            this.pointsRecords = new ArrayList<>();
        }

        this.pointsRecords.add(pointsRecord);
    }

    /**
     * 给用户添加收货地址
     *
     * @param deliveryAddress 收货地址
     */
    public void addAddress(DeliveryAddress deliveryAddress) {
        if (this.deliveryAddresses == null) {
            this.deliveryAddresses = new ArrayList<>();
        }

        this.deliveryAddresses.add(deliveryAddress);
    }

}
