/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Description 用户注册
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@Data
@Valid
public class UserRegistrationDTO {

    @NotBlank(message = "用户名不能为空")
    @Schema(description = "用户名称")
    private String userName;

    @NotBlank(message = "密码不能为空")
    @Schema(description = "用户密码")
    private String password;

    @Email(message = "请输入正确的邮箱格式")
    @Schema(description = "用户邮箱")
    private String email;

    @NotBlank(message = "手机号不能为空")
    @Schema(description = "用户手机号")
    private String phone;

}
