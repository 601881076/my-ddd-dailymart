package com.dailymart.module.customer.infrastructure.converter;

import com.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.dailymart.module.customer.infrastructure.dao.entity.CustomerUserDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * Description 用户转换器。
 * 基础设施层转换器，负责将领域层转换成DO层
 * Author tanyi
 * Date 2026/6/15
 * Version 1.0
 **/
@Mapper(componentModel = "spring")
public interface CustomerUserConverter {


    @Mappings({
            @Mapping(target = "customerId", source = "customerUser.id.value"),
            @Mapping(target = "userName", source = "customerUser.userName.userName"),
            @Mapping(target = "points", source = "customerUser.points.value"),
            @Mapping(target = "password", source = "customerUser.password.password"),
            @Mapping(target = "phone", source = "customerUser.phone.phone"),
            @Mapping(target = "email", source = "customerUser.email.email"),
    })
    CustomerUserDO domainToDO(CustomerUser customerUser);
}
