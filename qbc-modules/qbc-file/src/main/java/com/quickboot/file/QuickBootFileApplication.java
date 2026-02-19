package com.quickboot.file;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 文件服务启动类
 */
@SpringBootApplication(scanBasePackages = {"com.quickboot"})
@MapperScan("com.quickboot.file.mapper")
public class QuickBootFileApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuickBootFileApplication.class, args);
    }
}
