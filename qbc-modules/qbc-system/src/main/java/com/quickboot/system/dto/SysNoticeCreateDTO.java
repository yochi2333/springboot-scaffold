package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 创建通知公告请求
 */
@Data
@Schema(description = "创建通知公告请求")
public class SysNoticeCreateDTO {

    @NotBlank(message = "公告标题不能为空")
    @Schema(description = "公告标题")
    private String noticeTitle;

    @NotBlank(message = "公告类型不能为空")
    @Schema(description = "公告类型: 1=通知, 2=公告")
    private String noticeType;

    @Schema(description = "公告内容")
    private String noticeContent;

    @Schema(description = "状态: 0=关闭, 1=正常")
    private Integer status;
}
