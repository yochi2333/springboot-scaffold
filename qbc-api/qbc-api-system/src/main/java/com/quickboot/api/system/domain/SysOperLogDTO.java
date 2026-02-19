package com.quickboot.api.system.domain;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志 DTO（跨服务传输）
 */
@Data
public class SysOperLogDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String title;
    private String operType;
    private String method;
    private String url;
    private String requestMethod;
    private String param;
    private String result;
    private String ip;
    private Integer status;
    private String errorMsg;
    private Long costTime;
    private Long operUserId;
    private LocalDateTime operTime;
}
