package com.quickboot.gen.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 代码预览VO
 */
@Data
@Schema(description = "代码预览")
public class GenPreviewVO {

    @Schema(description = "文件名")
    private String fileName;

    @Schema(description = "文件路径")
    private String filePath;

    @Schema(description = "文件内容")
    private String content;
}
