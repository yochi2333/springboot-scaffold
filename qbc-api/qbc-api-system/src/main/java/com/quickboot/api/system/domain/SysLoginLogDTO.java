package com.quickboot.api.system.domain;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 登录日志 DTO（跨服务传输）
 */
@Data
public class SysLoginLogDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String username;
    private String ip;
    private String userAgent;
    private Integer status;
    private String msg;
}
