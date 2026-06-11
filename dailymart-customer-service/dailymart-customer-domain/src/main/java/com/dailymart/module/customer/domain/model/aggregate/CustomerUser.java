package com.dailymart.module.customer.domain.model.aggregate;

import com.dailymart.module.customer.domain.model.entity.DeliveryAddress;
import com.dailymart.module.customer.domain.model.valueobject.Points;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * Description 用户聚合对象
 * Author   tanyi
 * Date 2026/3/10
 * Version 1.0
 **/
@Data
@Builder
public class CustomerUser {

    @Schema(description = "用户ID")
    private Long customerId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "用户密码")
    private String password;

    @Schema(description = "用户邮箱")
    private String email;

    @Schema(description = "用户手机号")
    private String phoneNumber;

    @Schema(description = "用户积分")
    private Points points;

    @Schema(description = "收货列表")
    private List<DeliveryAddress> deliveryAddresses;
    

}
