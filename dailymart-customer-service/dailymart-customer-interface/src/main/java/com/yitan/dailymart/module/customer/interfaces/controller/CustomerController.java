/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.interfaces.controller;

import com.yitan.dailymart.module.customer.application.dto.UserLoginDTO;
import com.yitan.dailymart.module.customer.application.dto.UserRegistrationDTO;
import com.yitan.dailymart.module.customer.application.resp.UserLoginResp;
import com.yitan.dailymart.module.customer.application.service.CustomerUserService;
import com.yitan.dailymart.module.customer.interfaces.factory.LoginDTOFactory;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Description 接口层
 * 用户管理
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@RestController
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Tag(name = "CustomerController", description = "C端用户管理")
public class CustomerController {
    private final CustomerUserService customerUserService;

    /**
     * 用户注册
     *
     * @param customerDTO 注册入参
     * @return 用户注册信息
     */
    @PostMapping("/api/customer/register")
    @Parameters(value = {@Parameter(name = "loginType", description = "登录类型", example = "USERNAME_PASSWORD"), @Parameter(name = "userName", description = "用户账号"),
            @Parameter(name = "phone", description = "手机号码"), @Parameter(name = "smsCode", description = "短信验证码"), @Parameter(name = "email", description = "邮箱"),
            @Parameter(name = "emailCode", description = "邮箱验证码")})
    @Operation(summary = "用户注册")
    public UserRegistrationDTO register(@RequestBody UserRegistrationDTO customerDTO) {
        return customerUserService.register(customerDTO);
    }

    @PostMapping("/api/customer/login")
    @Operation(summary = "用户登录")
    public UserLoginResp login(@RequestBody Map<String, String> parameters) {
        UserLoginDTO loginDTO = LoginDTOFactory.getLoginDTO(parameters);
        return customerUserService.login(loginDTO);
    }
}
