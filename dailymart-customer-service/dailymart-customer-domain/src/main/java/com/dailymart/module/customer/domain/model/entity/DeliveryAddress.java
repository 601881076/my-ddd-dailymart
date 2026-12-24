/*
 * DailyMart
 */

package com.dailymart.module.customer.domain.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Description 收货地址
 * Author   tanyi
 * Date 2026/6/11
 * Version 1.0
 **/
@Data
public class DeliveryAddress {

    @Schema(description = "收货地址ID")
    private Long deliveryId;

    @Schema(description = "用户ID")
    private Long customerId;

    @Schema(description = "区")
    private String region;

    @Schema(description = "市")
    private String city;

    @Schema(description = "省")
    private String province;

    @Schema(description = "详细地址")
    private String detailAddress;

    @Schema(description = "收件人姓名")
    private String name;

    @Schema(description = "收件人电话")
    private String phone;
}
