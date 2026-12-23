package com.dailymart.module.customer.application.service;

import com.dailymart.module.customer.application.assembler.CustomerUserAssembler;
import com.dailymart.module.customer.application.dto.UserLoginDTO;
import com.dailymart.module.customer.application.dto.UserRegistrationDTO;
import com.dailymart.module.customer.application.provider.LoginProvider;
import com.dailymart.module.customer.application.resp.UserLoginResp;
import com.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.dailymart.module.customer.domain.model.dp.CustomerUserEmail;
import com.dailymart.module.customer.domain.model.dp.CustomerUserName;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPassword;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPhone;
import com.dailymart.module.customer.domain.model.event.UserRegisteredEvent;
import com.dailymart.module.customer.domain.repository.CustomerUserRepository;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Description
 * 应用层服务
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class CustomerUserService {
    private final CustomerUserRepository customerUserRepository;
    private final CustomerUserAssembler customerUserAssembler;
    private final ApplicationEventPublisher eventPublisher;

    @Schema(description = "登录策略列表")
    private final List<LoginProvider> providers;

    /**
     * 用户登录
     *
     * @param userLoginDTO 登录入参
     * @return 用户信息
     */
    public UserLoginResp login(UserLoginDTO userLoginDTO) {
        return providers.stream()
                .filter(provider -> provider.supports(userLoginDTO.getLoginType()))
                .findFirst()
                .map(provider -> provider.login(userLoginDTO))
                .orElseThrow(() -> new IllegalArgumentException("Unsupported login method :" + userLoginDTO.getClass().getName()));
    }


    /**
     * 用户注册
     *
     * @param userRegistrationDTO 用户注册DTO
     * @return 用户注册信息
     */
    @Transactional(rollbackFor = Exception.class)
    public UserRegistrationDTO register(UserRegistrationDTO userRegistrationDTO) {
        // 校验用户是否存在
        boolean exists = existsByUserNameOrEmailOrTelephone(userRegistrationDTO.getUserName(),
                userRegistrationDTO.getEmail(), userRegistrationDTO.getPhone());
        if (exists) {
            throw new RuntimeException("User already exists");
        }

        CustomerUser customerUser = CustomerUser.builder()
                .userName(new CustomerUserName(userRegistrationDTO.getUserName()))
                .phone(new CustomerUserPhone(userRegistrationDTO.getPhone()))
                .email(new CustomerUserEmail(userRegistrationDTO.getEmail()))
                .password(CustomerUserPassword.fromPlainText(userRegistrationDTO.getPassword()))
                .build();

        CustomerUser registerUser = customerUserRepository.save(customerUser);

        // 发布用户注册事件
        eventPublisher.publishEvent(new UserRegisteredEvent(registerUser));

        return customerUserAssembler.domainToDTO(registerUser);
    }

    public boolean existsByUserNameOrEmailOrTelephone(String userName, String email, String phone) {
        Long count = customerUserRepository.countByUserNameOrEmailOrTelephone(userName, email, phone);
        log.info("记录条数{}", count);
        return count >= 1;
    }
}
