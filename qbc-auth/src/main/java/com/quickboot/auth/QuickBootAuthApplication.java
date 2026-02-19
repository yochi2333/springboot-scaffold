package com.quickboot.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 认证中心启动类
 */
@SpringBootApplication(scanBasePackages = {"com.quickboot"})
@EnableFeignClients(basePackages = "com.quickboot.api")
public class QuickBootAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuickBootAuthApplication.class, args);
    }
}
