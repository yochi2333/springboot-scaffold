package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 通知公告查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "通知公告查询请求")
public class SysNoticeQueryDTO extends PageQuery {

    @Schema(description = "公告标题(模糊)")
    private String noticeTitle;

    @Schema(description = "公告类型: 1=通知, 2=公告")
    private String noticeType;

    @Schema(description = "创建者(模糊)")
    private String createBy;
}
