package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 创建参数配置请求
 */
@Data
@Schema(description = "创建参数配置请求")
public class SysConfigCreateDTO {

    @NotBlank(message = "参数名称不能为空")
    @Schema(description = "参数名称")
    private String configName;

    @NotBlank(message = "参数键名不能为空")
    @Schema(description = "参数键名")
    private String configKey;

    @NotBlank(message = "参数键值不能为空")
    @Schema(description = "参数键值")
    private String configValue;

    @Schema(description = "系统内置: Y=是, N=否")
    private String configType;

    @Schema(description = "备注")
    private String remark;
}
