package com.quickboot.gen.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 表信息VO
 */
@Data
@Schema(description = "表信息")
public class TableInfoVO {

    @Schema(description = "表名")
    private String tableName;

    @Schema(description = "表注释")
    private String tableComment;

    @Schema(description = "创建时间")
    private String createTime;
}
