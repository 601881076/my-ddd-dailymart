/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Description 用户登录返回实体
 * Author
 * Date 2026/7/9
 * Version 1.0
 **/
@Data
@Schema(description = "用户注册响应")
public class UserLoginResp {

    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "token")
    private String accessToken;
}
