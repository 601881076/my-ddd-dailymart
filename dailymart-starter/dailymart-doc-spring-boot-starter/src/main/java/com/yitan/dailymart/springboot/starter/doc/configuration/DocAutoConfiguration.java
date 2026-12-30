/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.doc.configuration;

import com.yitan.dailymart.springboot.starter.doc.properties.DailyMartDocProperties;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * Description 接口文档自动装配类
 * <p>
 * 基于 SpringDoc / OpenAPI 3 规范自动注册 {@link OpenAPI} Bean，
 * 供各业务微服务引入 {@code dailymart-doc-spring-boot-starter} 后开箱即用，
 * 文档元信息通过配置文件中的 {@code dailymart.doc.*} 属性动态注入。
 * Author
 * Date 2026/12/30
 * Version 1.0
 **/
// 声明为 Spring Boot 3 自动装配类（配合 META-INF/spring/...AutoConfiguration.imports 加载）
@AutoConfiguration
// 启用 DailyMartDocProperties 配置属性绑定（读取 dailymart.doc.*）
@EnableConfigurationProperties(DailyMartDocProperties.class)
// 仅当 springdoc.api-docs.enabled=true 或未显式配置（默认开启）时生效
@ConditionalOnProperty(name = {"springdoc.api-docs.enabled"}, matchIfMissing = true, havingValue = "true")
public class DocAutoConfiguration {

    /**
     * 文档配置属性（标题、描述、版本号等）
     */
    private final DailyMartDocProperties properties;

    /**
     * 构造注入文档配置属性。
     *
     * @param properties 绑定自配置文件 {@code dailymart.doc.*} 的文档属性对象
     */
    public DocAutoConfiguration(DailyMartDocProperties properties) {
        this.properties = properties;
    }

    /**
     * 注册 OpenAPI 文档核心对象。
     * <p>
     * SpringDoc 会读取该 Bean 生成 OpenAPI 3 接口描述（如 /v3/api-docs），
     * 并交由 Swagger UI / Knife4j 页面渲染展示。
     *
     * @return 包含文档基本信息与外部文档链接的 OpenAPI 对象
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                // 设置文档基本信息：标题、描述、版本、联系人、许可协议
                .info(apiInfo())
                // 设置外部参考文档链接，展示在文档首页
                .externalDocs(new ExternalDocumentation()
                        // 外部文档说明文字
                        .description("我的知识星球")
                        // 外部文档访问地址
                        .url("https://wx.zsxq.com/dweb2/index/group/28851454115211"));
    }

    /**
     * 构建接口文档的基本信息。
     * <p>
     * 标题、描述、版本号从外部配置属性 {@link #properties} 动态读取，
     * 联系人和许可协议使用项目统一默认值。
     *
     * @return 封装文档元数据的 Info 对象
     */
    private Info apiInfo() {
        return new Info()
                // 文档标题（来自 dailymart.doc.title）
                .title(properties.getTitle())
                // 文档描述（来自 dailymart.doc.description）
                .description(properties.getDescription())
                // 文档版本号（来自 dailymart.doc.version）
                .version(properties.getVersion())
                // 联系人信息：名称、主页、邮箱
                .contact(new Contact().name("Java日知录").url("https://javadaily.cn").email("jam.zhang11@gmail.com"))
                // 许可协议信息：名称及协议链接
                .license(new License().name("许可协议").url("https://www.gnu.org/licenses/"));
    }

}