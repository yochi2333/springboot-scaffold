package com.quickboot.monitor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.quickboot"})
@EnableFeignClients(basePackages = "com.quickboot.api")
public class QuickBootMonitorApplication {
    public static void main(String[] args) {
        SpringApplication.run(QuickBootMonitorApplication.class, args);
    }
}
