/*
 * DailyMart
 */

package com.dailymart.module.customer.infrastructure.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Description 用户 DO 层
 *
 * 该层与数据库交互
 *
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
@Data
@TableName("customer_user")
public class CustomerUserDO {

    @TableId(type = IdType.AUTO)
    @Schema(description = "用户ID")
    private Long customerId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "用户密码")
    private String password;

    @Schema(description = "用户邮箱")
    private String email;

    @Schema(description = "用户名称")
    private String phone;

    @Schema(description = "用户积分")
    private int points;

}
