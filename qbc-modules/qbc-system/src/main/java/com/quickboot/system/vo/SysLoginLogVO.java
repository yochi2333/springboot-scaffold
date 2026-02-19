package com.quickboot.system.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 登录日志信息
 */
@Data
@Schema(description = "登录日志信息")
public class SysLoginLogVO {

    @Schema(description = "日志ID")
    private Long id;

    @Schema(description = "登录用户名")
    private String username;

    @Schema(description = "登录IP")
    private String ip;

    @Schema(description = "浏览器")
    private String browser;

    @Schema(description = "操作系统")
    private String os;

    @Schema(description = "登录状态: 0=失败, 1=成功")
    private Integer status;

    @Schema(description = "提示消息")
    private String msg;

    @Schema(description = "登录时间")
    private LocalDateTime loginTime;
}
