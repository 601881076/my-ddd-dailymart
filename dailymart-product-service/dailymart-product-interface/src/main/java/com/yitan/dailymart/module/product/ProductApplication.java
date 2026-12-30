/*
 * DailyMart
 */

package com.yitan.dailymart.module.product;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Description
 *
 * 商品服务启动类
 * Author
 * Date 2026/12/29
 * Version 1.0
 **/
@SpringBootApplication
@Slf4j
public class ProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
        log.info("用户服务启动成功...");
    }
}
