/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.entity;

import lombok.Data;

/**
 * Description 收货地址
 * Author   tanyi
 * Date 2026/6/11
 * Version 1.0
 **/
@Data
public class DeliveryAddress {

    /**
     * 收货地址ID
     */
    private Long deliveryId;

    /**
     * 用户ID
     */
    private Long customerId;

    /**
     * 区
     */
    private String region;

    /**
     * 市
     */
    private String city;

    /**
     * 省
     */
    private String province;

    /**
     * 详细地址
     */
    private String detailAddress;

    /**
     * 收件人姓名
     */
    private String name;

    /**
     * 收件人电话
     */
    private String phone;
}
