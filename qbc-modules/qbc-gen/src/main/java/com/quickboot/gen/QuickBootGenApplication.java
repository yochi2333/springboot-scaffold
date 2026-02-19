package com.quickboot.gen;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.quickboot"})
@MapperScan("com.quickboot.gen.mapper")
@EnableFeignClients(basePackages = "com.quickboot.api")
public class QuickBootGenApplication {
    public static void main(String[] args) {
        SpringApplication.run(QuickBootGenApplication.class, args);
    }
}
