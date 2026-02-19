package com.quickboot.file.service.storage;

import com.quickboot.common.core.exception.BusinessException;
import io.minio.*;
import org.springframework.beans.factory.annotation.Value;

import java.io.InputStream;

/**
 * MinIO 文件存储实现
 */
public class MinioFileStorageService implements FileStorageService {

    private final MinioClient minioClient;

    @Value("${file.minio.bucket:quickboot}")
    private String bucket;

    @Value("${file.minio.endpoint:http://localhost:9000}")
    private String endpoint;

    public MinioFileStorageService(MinioClient minioClient) {
        this.minioClient = minioClient;
    }

    @Override
    public String upload(String path, InputStream inputStream, String contentType) {
        try {
            // 确保 bucket 存在
            boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucket).build());
            if (!exists) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
            }
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucket)
                    .object(path)
                    .stream(inputStream, -1, 10485760)
                    .contentType(contentType)
                    .build());
            return endpoint + "/" + bucket + "/" + path;
        } catch (Exception e) {
            throw new BusinessException(500, "MinIO 上传失败: " + e.getMessage());
        }
    }

    @Override
    public InputStream download(String path) {
        try {
            return minioClient.getObject(GetObjectArgs.builder()
                    .bucket(bucket)
                    .object(path)
                    .build());
        } catch (Exception e) {
            throw new BusinessException(500, "MinIO 下载失败: " + e.getMessage());
        }
    }

    @Override
    public void delete(String path) {
        try {
            minioClient.removeObject(RemoveObjectArgs.builder()
                    .bucket(bucket)
                    .object(path)
                    .build());
        } catch (Exception e) {
            throw new BusinessException(500, "MinIO 删除失败: " + e.getMessage());
        }
    }
}
