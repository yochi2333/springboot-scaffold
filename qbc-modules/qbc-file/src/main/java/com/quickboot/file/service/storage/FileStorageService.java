package com.quickboot.file.service.storage;

import java.io.InputStream;

/**
 * 文件存储策略接口
 */
public interface FileStorageService {

    /**
     * 上传文件
     *
     * @param path        存储路径 (如 2026/02/19/xxx.png)
     * @param inputStream 文件流
     * @param contentType MIME 类型
     * @return 访问 URL
     */
    String upload(String path, InputStream inputStream, String contentType);

    /**
     * 下载文件
     *
     * @param path 存储路径
     * @return 文件流
     */
    InputStream download(String path);

    /**
     * 删除文件
     *
     * @param path 存储路径
     */
    void delete(String path);
}
