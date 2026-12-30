/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.provider;

import com.yitan.dailymart.module.customer.application.dto.UserLoginDTO;
import com.yitan.dailymart.module.customer.application.dto.UsernamePasswordLoginDTO;
import com.yitan.dailymart.module.customer.application.enums.LoginType;
import com.yitan.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.yitan.dailymart.module.customer.domain.repository.CustomerUserRepository;
import com.yitan.dailymart.springboot.starter.common.exception.ClientException;
import com.yitan.dailymart.springboot.starter.common.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Description 用户密码登录策略
 * Author
 * Date 2026/7/9
 * Version 1.0
 **/
@Component
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class UserNameLoginProvider extends AbstractLoginProvider {

    private final CustomerUserRepository customerUserRepository;

    /**
     * 登录认证
     *
     * @param loginDTO 登录入参
     * @return 用户聚合对象
     */
    @Override
    protected CustomerUser authenticate(UserLoginDTO loginDTO) {
        UsernamePasswordLoginDTO usernamePasswordLoginDTO = (UsernamePasswordLoginDTO) loginDTO;

        CustomerUser actualUser = customerUserRepository.findBasicInfoByUserName(usernamePasswordLoginDTO.getUsername());

        if (ObjectUtils.isEmpty(actualUser)) {
            throw new UserNotFoundException();
        }

        if (!actualUser.getPassword().matches(usernamePasswordLoginDTO.getPassword())) {
            throw new ClientException("用户名密码错误");
        }

        return actualUser;
    }

    /**
     * 校验参数
     *
     * @param loginDTO 登录入参
     */
    @Override
    protected void preAuthenticationCheck(UserLoginDTO loginDTO) {
        UsernamePasswordLoginDTO usernamePasswordLoginDTO = (UsernamePasswordLoginDTO) loginDTO;
        if (StringUtils.isEmpty(usernamePasswordLoginDTO.getUsername()) || StringUtils.isEmpty(usernamePasswordLoginDTO.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
    }

    /**
     * 判定子类支持的登录类型
     *
     * @param loginType 登录类型
     * @return true-支持; false-不支持;
     */
    @Override
    public boolean supports(LoginType loginType) {
        return loginType.equals(LoginType.USERNAME_PASSWORD);
    }
}
