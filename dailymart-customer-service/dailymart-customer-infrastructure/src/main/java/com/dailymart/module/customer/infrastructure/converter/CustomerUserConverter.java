package com.dailymart.module.customer.infrastructure.converter;

import com.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.dailymart.module.customer.domain.model.dp.CustomerUserPassword;
import com.dailymart.module.customer.domain.model.valueobject.UserId;
import com.dailymart.module.customer.infrastructure.dao.entity.CustomerUserDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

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

    @Mappings({
            @Mapping(target = "id", source = "customerId", qualifiedByName = "mapUserId"),
            @Mapping(source = "points", target = "points.value"),
            @Mapping(source = "password", target = "password", qualifiedByName = "mapPassword"),
            @Mapping(source = "phone", target = "phone.phone"),
            @Mapping(source = "email", target = "email.email"),
            @Mapping(source = "userName", target = "userName.userName"),
    })
    CustomerUser fromData(CustomerUserDO customerUserDO);

    @Named("mapUserId")
    default UserId mapUserId(Long customerId) {
        return new UserId(customerId);
    }

    @Named("mapPassword")
    default CustomerUserPassword mapPassword(String password) {
        return CustomerUserPassword.fromHashed(password);
    }

}
