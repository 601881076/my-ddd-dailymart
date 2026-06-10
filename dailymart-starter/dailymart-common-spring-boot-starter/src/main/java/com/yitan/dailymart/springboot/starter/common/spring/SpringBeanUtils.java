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

package com.yitan.dailymart.springboot.starter.common.spring;

import org.springframework.context.ApplicationContext;

import java.util.Map;

/**
 * SpringBeanUtils
 * @author jam
 * 公众号：JAVA日知录
 * @date 2023/11/18 09:57
 */
public final class SpringBeanUtils {
    
    private static final SpringBeanUtils INSTANCE = new SpringBeanUtils();
    
    private ApplicationContext applicationContext;
    
    private SpringBeanUtils() {
    }
    
    public static SpringBeanUtils getInstance() {
        return INSTANCE;
    }
    
    /**
     * 通过name获取 Bean.
     *
     * @param name bean name
     * @return bean
     */
    public Object getBean(String name) {
        return applicationContext.getBean(name);
    }
    
    /**
     * 通过class获取Bean.
     * @param type class类型
     * @param  <T> 类型
     * @return bean
     */
    public <T> T getBean(Class<T> type) {
        return applicationContext.getBean(type);
    }
    
    /**
     * 通过name,以及Clazz返回指定的Bean
     *
     * @param name bean 名称
     * @param type 类型
     * @param  <T> 类型泛化
     * @return bean
     */
    public <T> T getBean(String name, Class<T> type) {
        return applicationContext.getBean(name, type);
    }
    
    /**
     * 通过class获取bean map对象
     * @param type 类型
     */
    public <T> Map<String, T> getBeansOfType(Class<T> type) {
        return applicationContext.getBeansOfType(type);
    }
    
    /**
     * set application context.
     *
     * @param applicationContext application context
     */
    public void setApplicationContext(final ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }
}
