package com.dailymart.module.customer.domain.model.aggregate;

import lombok.Builder;
import lombok.Data;

/**
 * @Description 用户聚合对象
 * @Auther feishi
 * @Date 2026/3/10
 * @Version 1.0
 **/
@Data
@Builder
public class CustomerUser {

    private Long customerId;

}
