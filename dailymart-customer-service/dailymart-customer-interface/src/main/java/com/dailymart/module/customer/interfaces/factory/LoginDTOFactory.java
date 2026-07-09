package com.dailymart.module.customer.interfaces.factory;

import com.dailymart.module.customer.application.dto.UserLoginDTO;
import com.dailymart.module.customer.application.dto.UsernamePasswordLoginDTO;
import com.dailymart.module.customer.application.enums.LoginType;

import java.util.Map;
import java.util.Optional;

/**
 * Description 登录业务参数转换工厂
 * 这个工厂的作用是根据前端接口传入的登录类型，转换成对应的参数对象
 * Author
 * Date 2026/7/9
 * Version 1.0
 **/
public class LoginDTOFactory {

    public static UserLoginDTO getLoginDTO(Map<String, String> parameters) {
        String loginTypeStr = parameters.get("loginType");

        LoginType loginType = Optional.ofNullable(loginTypeStr)
                .map(String::toUpperCase)
                .map(LoginType::parseLoginType)
                .orElseThrow(() -> new RuntimeException("loginType must be provided"));

        return switch (loginType) {
            case USERNAME_PASSWORD -> new UsernamePasswordLoginDTO(parameters.get("userName"), parameters.get("password"));
            case PHONE_SMS -> null;
            case EMAIL_CODE -> null;
        };
    }
}
