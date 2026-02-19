package com.quickboot.file.config;

import com.quickboot.file.service.storage.FileStorageService;
import com.quickboot.file.service.storage.LocalFileStorageService;
import com.quickboot.file.service.storage.MinioFileStorageService;
import io.minio.MinioClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

/**
 * 文件存储配置，根据 file.storage 属性选择存储实现
 */
@Configuration
public class FileStorageConfig {

    @Bean
    @ConditionalOnProperty(name = "file.storage", havingValue = "local", matchIfMissing = true)
    public FileStorageService localFileStorageService() {
        return new LocalFileStorageService();
    }

    @Bean
    @ConditionalOnProperty(name = "file.storage", havingValue = "minio")
    public MinioClient minioClient(
            @Value("${file.minio.endpoint}") String endpoint,
            @Value("${file.minio.access-key}") String accessKey,
            @Value("${file.minio.secret-key}") String secretKey) {
        return MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, secretKey)
                .build();
    }

    @Bean
    @ConditionalOnProperty(name = "file.storage", havingValue = "minio")
    public FileStorageService minioFileStorageService(MinioClient minioClient) {
        return new MinioFileStorageService(minioClient);
    }
}
