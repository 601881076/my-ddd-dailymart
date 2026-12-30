/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.doc.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Description 文档配置类
 * Author
 * Date 2026/12/30
 * Version 1.0
 **/
@ConfigurationProperties(prefix = "dailymart.doc")
@Data
public class DailyMartDocProperties {
    private String title;
    private String description;
    private String version;
}
