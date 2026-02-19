package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志实体
 */
@Data
@TableName("sys_oper_log")
public class SysOperLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 日志ID */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /** 操作模块 */
    private String title;

    /** 操作类型 */
    private String operType;

    /** 请求方法 */
    private String method;

    /** 请求URL */
    private String url;

    /** 请求方式 */
    private String requestMethod;

    /** 请求参数 */
    private String param;

    /** 返回结果 */
    private String result;

    /** 操作人IP */
    private String ip;

    /** 操作状态: 0=失败, 1=成功 */
    private Integer status;

    /** 错误信息 */
    private String errorMsg;

    /** 耗时（毫秒） */
    private Long costTime;

    /** 操作人ID */
    private Long operUserId;

    /** 操作时间 */
    private LocalDateTime operTime;
}
