/*
 * DailyMart
 */

/*
 * DailyMart is a microservice-based e-commerce project implemented
 * with Domain-Driven Design (DDD).
 * Copyright (C) 2023 Java日知录
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.yitan.dailymart.springboot.starter.common.configuration;

import com.yitan.dailymart.springboot.starter.common.spring.DailyMartApplicationContextAware;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

/**
 * 自动装配器
 */
@SpringBootConfiguration
public class BaseAutoConfiguration {

    // @Bean
    // @ConditionalOnMissingBean
    // public SpringContextHolder springContextHolder() {
    // return new SpringContextHolder();
    // }

    @Bean
    @ConditionalOnMissingBean
    public DailyMartApplicationContextAware applicationContextAware() {
        return new DailyMartApplicationContextAware();
    }

}
