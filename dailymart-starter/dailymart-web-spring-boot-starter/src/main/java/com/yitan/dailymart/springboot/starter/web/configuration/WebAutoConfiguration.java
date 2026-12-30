/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.web.configuration;

import com.yitan.dailymart.springboot.starter.web.GlobalExceptionHandler;
import com.yitan.dailymart.springboot.starter.web.GlobalResponseBodyAdvice;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;

/**
 * Description
 * Author
 * Date 2026/12/16
 * Version 1.0
 **/
@AutoConfiguration // 告诉 Spring Boot，这是一个应用配置类
@ConditionalOnWebApplication // 只有当前应用是 Web 应用时，这个配置类才生效
public class WebAutoConfiguration {

    /**
     * 自定义全局异常处理器
     */
    @Bean
    @ConditionalOnMissingBean(GlobalExceptionHandler.class)
    public GlobalExceptionHandler dailyMartGlobalExceptionHandler() {
        return new GlobalExceptionHandler();
    }

    /**
     *  接口自动包装
     */
    @Bean
    @ConditionalOnMissingBean(GlobalResponseBodyAdvice.class)
    public GlobalResponseBodyAdvice dailyMartGlobalResponseBodyAdvice() {
        return new GlobalResponseBodyAdvice();
    }
}
