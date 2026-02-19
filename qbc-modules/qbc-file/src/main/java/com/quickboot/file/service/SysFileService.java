package com.quickboot.file.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.PageQuery;
import com.quickboot.file.entity.SysFile;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件服务接口
 */
public interface SysFileService extends IService<SysFile> {

    /**
     * 上传文件
     */
    SysFile upload(MultipartFile file);

    /**
     * 下载文件
     */
    byte[] download(Long fileId);

    /**
     * 删除文件
     */
    void deleteFile(Long fileId);

    /**
     * 分页查询
     */
    PageResult<SysFile> page(PageQuery query);
}
