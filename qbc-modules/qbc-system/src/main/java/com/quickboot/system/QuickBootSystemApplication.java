package com.quickboot.system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 系统服务启动类
 */
@SpringBootApplication(scanBasePackages = {"com.quickboot"})
@MapperScan("com.quickboot.system.mapper")
@EnableFeignClients(basePackages = "com.quickboot.api")
public class QuickBootSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuickBootSystemApplication.class, args);
    }
}
