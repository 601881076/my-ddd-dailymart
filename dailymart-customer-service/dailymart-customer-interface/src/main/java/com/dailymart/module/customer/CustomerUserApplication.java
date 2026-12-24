/*
 * DailyMart
 */

package com.dailymart.module.customer;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Description 接口层启动类
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@SpringBootApplication
@MapperScan("com.dailymart.module.customer.infrastructure.dao.mapper")
@Slf4j
public class CustomerUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerUserApplication.class, args);
        log.info("用户服务启动成功...");
    }
}
