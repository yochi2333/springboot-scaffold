package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 登录日志查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "登录日志查询请求")
public class SysLoginLogQueryDTO extends PageQuery {

    @Schema(description = "登录用户名")
    private String username;

    @Schema(description = "登录IP")
    private String ip;

    @Schema(description = "登录状态: 0=失败, 1=成功")
    private Integer status;

    @Schema(description = "开始时间")
    private LocalDateTime beginTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}
