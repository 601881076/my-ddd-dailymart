/*
 * DailyMart
 */

package com.yitan.dailymart.gateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * Description 网关服务
 * Author
 * Date 2026/12/30
 * Version 1.0
 **/

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class GatewayApplication {

    public static void main(String[] args) throws UnknownHostException {
        ConfigurableApplicationContext application = SpringApplication.run(GatewayApplication.class, args);
        //         DelayMessageUtils bean = application.getBean(DelayMessageUtils.class);
        //         bean.addQueueSeconds();
        // bean.put("jianzh5", "hello");
        // log.info(bean.get("jianzh5", String.class));

        Environment env = application.getEnvironment();
        String ip = InetAddress.getLocalHost().getHostAddress();
        String port = env.getProperty("server.port");

        log.info("\n----------------------------------------------------------\n\t" + "Application DailyMart-Gateway is running! Access URLs:\n\t" + "Local: \t\thttp://localhost:" + port + "/\n\t"
                + "External: \thttp://" + ip + ":" + port + "/\n\t" + "Swagger-UI: \t\thttp://" + ip + ":" + port + "/doc.html\n" + "----------------------------------------------------------");
    }
}
