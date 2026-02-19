package com.quickboot.file.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 系统文件
 */
@Data
@TableName("sys_file")
public class SysFile {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /** 原始文件名 */
    private String name;

    /** 存储路径 */
    private String path;

    /** 访问URL */
    private String url;

    /** 文件大小(字节) */
    private Long size;

    /** MIME类型 */
    private String type;

    /** 存储方式(local/minio) */
    private String storage;

    /** 上传人 */
    private String createBy;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableLogic
    private Integer deleted;
}
