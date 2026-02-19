package com.quickboot.system.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 操作日志信息
 */
@Data
@Schema(description = "操作日志信息")
public class SysOperLogVO {

    @Schema(description = "日志ID")
    private Long id;

    @Schema(description = "操作模块")
    private String title;

    @Schema(description = "操作类型")
    private String operType;

    @Schema(description = "请求方法")
    private String method;

    @Schema(description = "请求URL")
    private String url;

    @Schema(description = "请求方式")
    private String requestMethod;

    @Schema(description = "请求参数")
    private String param;

    @Schema(description = "返回结果")
    private String result;

    @Schema(description = "操作人IP")
    private String ip;

    @Schema(description = "操作状态: 0=失败, 1=成功")
    private Integer status;

    @Schema(description = "错误信息")
    private String errorMsg;

    @Schema(description = "耗时（毫秒）")
    private Long costTime;

    @Schema(description = "操作人ID")
    private Long operUserId;

    @Schema(description = "操作时间")
    private LocalDateTime operTime;
}
