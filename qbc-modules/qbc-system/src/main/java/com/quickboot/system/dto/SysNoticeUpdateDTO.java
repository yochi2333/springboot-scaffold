package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 更新通知公告请求
 */
@Data
@Schema(description = "更新通知公告请求")
public class SysNoticeUpdateDTO {

    @NotNull(message = "公告ID不能为空")
    @Schema(description = "公告ID")
    private Long id;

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
