/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.dto;

import com.yitan.dailymart.module.customer.application.enums.LoginType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Description 账号密码登录 DTO
 * Author
 * Date 2026/7/9
 * Version 1.0
 **/

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "账号密码登录DTO")
public class UsernamePasswordLoginDTO extends UserLoginDTO {

    @Schema(description = "用户名称")
    private final String username;

    @Schema(description = "用户密码")
    private final String password;

    @Override
    public LoginType getLoginType() {
        return LoginType.USERNAME_PASSWORD;
    }
}
