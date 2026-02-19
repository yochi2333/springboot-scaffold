package com.quickboot.file.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.domain.PageQuery;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.file.entity.SysFile;
import com.quickboot.file.mapper.SysFileMapper;
import com.quickboot.file.service.SysFileService;
import com.quickboot.file.service.storage.FileStorageService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 文件服务实现
 */
@Service
public class SysFileServiceImpl extends ServiceImpl<SysFileMapper, SysFile> implements SysFileService {

    @Resource
    private FileStorageService fileStorageService;

    @Value("${file.storage:local}")
    private String storageType;

    @Override
    public SysFile upload(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException(400, "上传文件不能为空");
        }
        String originalName = file.getOriginalFilename();
        String ext = "";
        if (originalName != null && originalName.contains(".")) {
            ext = originalName.substring(originalName.lastIndexOf("."));
        }
        // 按日期分目录: 2026/02/19/uuid.ext
        String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String storagePath = datePath + "/" + UUID.randomUUID().toString().replace("-", "") + ext;

        try (InputStream inputStream = file.getInputStream()) {
            String url = fileStorageService.upload(storagePath, inputStream, file.getContentType());

            SysFile sysFile = new SysFile();
            sysFile.setName(originalName);
            sysFile.setPath(storagePath);
            sysFile.setUrl(url);
            sysFile.setSize(file.getSize());
            sysFile.setType(file.getContentType());
            sysFile.setStorage(storageType);
            try {
                sysFile.setCreateBy(StpUtil.getLoginIdAsString());
            } catch (Exception ignored) {
            }
            save(sysFile);
            return sysFile;
        } catch (IOException e) {
            throw new BusinessException(500, "文件上传失败: " + e.getMessage());
        }
    }

    @Override
    public byte[] download(Long fileId) {
        SysFile sysFile = getById(fileId);
        if (sysFile == null) {
            throw new BusinessException(404, "文件不存在");
        }
        try (InputStream inputStream = fileStorageService.download(sysFile.getPath())) {
            return inputStream.readAllBytes();
        } catch (IOException e) {
            throw new BusinessException(500, "文件下载失败: " + e.getMessage());
        }
    }

    @Override
    public void deleteFile(Long fileId) {
        SysFile sysFile = getById(fileId);
        if (sysFile == null) {
            throw new BusinessException(404, "文件不存在");
        }
        fileStorageService.delete(sysFile.getPath());
        removeById(fileId);
    }

    @Override
    public PageResult<SysFile> page(PageQuery query) {
        Page<SysFile> page = lambdaQuery()
                .orderByDesc(SysFile::getCreateTime)
                .page(PageUtils.toPage(query));
        return new PageResult<>(page.getTotal(), page.getRecords());
    }
}
