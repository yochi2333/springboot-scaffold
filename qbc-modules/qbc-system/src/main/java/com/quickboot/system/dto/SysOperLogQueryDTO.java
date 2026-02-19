package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 操作日志查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "操作日志查询请求")
public class SysOperLogQueryDTO extends PageQuery {

    @Schema(description = "操作模块")
    private String title;

    @Schema(description = "操作类型")
    private String operType;

    @Schema(description = "操作状态: 0=失败, 1=成功")
    private Integer status;

    @Schema(description = "开始时间")
    private LocalDateTime beginTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}
