/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.infrastructure.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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

    /**
     * 用户ID
     */
    @TableId(type = IdType.AUTO)
    private Long customerId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 用户手机号
     */
    private String phone;

    /**
     * 用户积分
     */
    private int points;

}
