package com.dailymart.module.customer.application.assembler;

import com.dailymart.module.customer.application.dto.UserRegistrationDTO;
import com.dailymart.module.customer.application.resp.UserLoginResp;
import com.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * Description
 * Entity 转换器
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@Mapper(componentModel = "spring")
public interface CustomerUserAssembler {

    @Mappings({
            @Mapping(target = "userName", source = "customerUser.userName.userName"),
            @Mapping(target = "password", ignore = true),
            @Mapping(target = "phone", source = "customerUser.phone.phone"),
            @Mapping(target = "email", source = "customerUser.email.email"),
    })
    UserRegistrationDTO domainToDTO(CustomerUser customerUser);

    @Mappings({
            @Mapping(target = "userName", source = "customerUser.userName.userName"),
            @Mapping(target = "id", source = "customerUser.id.value")
    })
    UserLoginResp customerUserToLoginResp(CustomerUser customerUser);
}
