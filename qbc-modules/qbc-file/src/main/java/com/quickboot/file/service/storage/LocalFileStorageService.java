package com.quickboot.file.service.storage;

import com.quickboot.common.core.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * 本地文件存储实现
 */
public class LocalFileStorageService implements FileStorageService {

    @Value("${file.local.path:./upload}")
    private String basePath;

    @Value("${file.local.domain:http://localhost:9204}")
    private String domain;

    @Override
    public String upload(String path, InputStream inputStream, String contentType) {
        try {
            Path filePath = Paths.get(basePath, path);
            Files.createDirectories(filePath.getParent());
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            return domain + "/file/download/local/" + path;
        } catch (IOException e) {
            throw new BusinessException(500, "文件上传失败: " + e.getMessage());
        }
    }

    @Override
    public InputStream download(String path) {
        try {
            Path filePath = Paths.get(basePath, path);
            return Files.newInputStream(filePath);
        } catch (IOException e) {
            throw new BusinessException(500, "文件下载失败: " + e.getMessage());
        }
    }

    @Override
    public void delete(String path) {
        try {
            Path filePath = Paths.get(basePath, path);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new BusinessException(500, "文件删除失败: " + e.getMessage());
        }
    }
}
