/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.provider;

import com.yitan.dailymart.module.customer.application.assembler.CustomerUserAssembler;
import com.yitan.dailymart.module.customer.application.dto.UserLoginDTO;
import com.yitan.dailymart.module.customer.application.enums.LoginType;
import com.yitan.dailymart.module.customer.application.resp.UserLoginResp;
import com.yitan.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.nimbusds.jose.JOSEException;
import com.yitan.dailymart.springboot.starter.common.toolkit.JwtUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Description 登录模版接口
 * Author
 * Date 2026/7/9
 * Version 1.0
 **/
@Component
@Slf4j
public abstract class AbstractLoginProvider implements LoginProvider {
    @Resource
    protected CustomerUserAssembler customerUserAssembler;

    /**
     * 登录
     *
     * @param loginDTO 登录入参
     * @return 响应参数
     */
    @Override
    public UserLoginResp login(UserLoginDTO loginDTO) {
        log.info("login start >>>: {}", loginDTO);
        // 校验参数
        preAuthenticationCheck(loginDTO);

        // 认证登录
        CustomerUser customerUser = authenticate(loginDTO);
        UserLoginResp userLoginResp = customerUserAssembler.customerUserToLoginResp(customerUser);

        // 生成 access token
        String accessToken = generateAccessToken(userLoginResp.getUserName());
        userLoginResp.setAccessToken(accessToken);

        log.info("login end >>>: {}", userLoginResp);

        return userLoginResp;
    }

    /**
     * 生成 access token
     * @param subject  用户名称
     * @return  accessToken
     */
    private String generateAccessToken(String subject) {
        try {
            return JwtUtil.createJWT(subject);
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 登录认证
     *
     * @param loginDTO 登录入参
     * @return 用户聚合对象
     */
    protected abstract CustomerUser authenticate(UserLoginDTO loginDTO);

    /**
     * 校验参数
     *
     * @param loginDTO 登录入参
     */
    protected abstract void preAuthenticationCheck(UserLoginDTO loginDTO);

    @Override
    public abstract boolean supports(LoginType loginType);
}
