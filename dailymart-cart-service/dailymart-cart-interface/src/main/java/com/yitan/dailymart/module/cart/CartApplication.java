/*
 * DailyMart
 */

package com.yitan.dailymart.module.cart;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import java.net.InetAddress;
import java.net.UnknownHostException;

@SpringBootApplication
// 扫描 feign client 位置
@EnableFeignClients("com.yitan.dailymart.module.cart.infrastructure.acl")
@Slf4j
public class CartApplication {
    public static void main(String[] args) throws UnknownHostException {
        ConfigurableApplicationContext application = SpringApplication.run(CartApplication.class, args);

        Environment env = application.getEnvironment();
        String ip = InetAddress.getLocalHost().getHostAddress();
        String port = env.getProperty("server.port");

        log.info("\n----------------------------------------------------------\n\t" + "Application DailyMart-Gateway is running! Access URLs:\n\t" + "Local: \t\thttp://localhost:" + port + "/\n\t"
                + "External: \thttp://" + ip + ":" + port + "/\n\t" + "Swagger-UI: \t\thttp://" + ip + ":" + port + "/doc.html\n" + "----------------------------------------------------------");
    }
}
