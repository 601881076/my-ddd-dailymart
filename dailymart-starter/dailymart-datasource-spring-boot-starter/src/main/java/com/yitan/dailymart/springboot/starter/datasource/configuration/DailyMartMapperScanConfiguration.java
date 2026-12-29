/*
 * DailyMart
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

package com.yitan.dailymart.springboot.starter.datasource.configuration;

import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Description:
 * 自定义数据模块自动配置类
 * @author Jam
 * @date 2023/8/16 9:51
 */
@SpringBootConfiguration
public class DailyMartMapperScanConfiguration {

    /**
     * 配置统一拦截地址，这样就不再需要在启动类上指定@MapperScan注解，适用于项目中统一模块路径
     * 20230925 修复，将这个bean独立到一个单独的配置文件中，如果放在同一个配置类中此Bean会优先于配置类，这就导致配置类中读取不到Properties的值
     */
    @Bean
    public MapperScannerConfigurer mapperScannerConfigurer() {
        MapperScannerConfigurer scannerConfigurer = new MapperScannerConfigurer();
        scannerConfigurer.setBasePackage("com.jianzh5.dailymart.module.*.infrastructure.dao.mapper"); // 替换成您的 Mapper 接口所在的包名
        return scannerConfigurer;
    }

}
