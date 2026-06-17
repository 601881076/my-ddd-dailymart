package com.dailymart.module.customer.application.service;

import com.dailymart.module.customer.application.assembler.CustomerUserAssembler;
import com.dailymart.module.customer.application.dto.UserRegistrationDTO;
import com.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.dailymart.module.customer.domain.model.dp.CustomerUserEmail;
import com.dailymart.module.customer.domain.model.dp.CustomerUserName;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPassword;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPhone;
import com.dailymart.module.customer.domain.repository.CustomerUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    /**
     * 用户注册
     *
     * @param userRegistrationDTO 用户注册DTO
     * @return 用户注册信息
     */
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
        return customerUserAssembler.domainToDTO(registerUser);
    }

    public boolean existsByUserNameOrEmailOrTelephone(String userName, String email, String phone) {
        Long count = customerUserRepository.countByUserNameOrEmailOrTelephone(userName,email,phone);
        log.info("记录条数{}",count);
        return count >= 1;
    }
}
