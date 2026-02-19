package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 更新字典类型请求
 */
@Data
@Schema(description = "更新字典类型请求")
public class SysDictTypeUpdateDTO {

    @NotNull(message = "字典类型ID不能为空")
    @Schema(description = "字典类型ID")
    private Long id;

    @NotBlank(message = "字典名称不能为空")
    @Schema(description = "字典名称")
    private String dictName;

    @NotBlank(message = "字典类型不能为空")
    @Schema(description = "字典类型")
    private String dictType;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;

    @Schema(description = "备注")
    private String remark;
}
