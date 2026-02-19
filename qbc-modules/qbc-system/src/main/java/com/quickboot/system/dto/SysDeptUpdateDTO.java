package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 更新部门请求
 */
@Data
@Schema(description = "更新部门请求")
public class SysDeptUpdateDTO {

    @NotNull(message = "部门ID不能为空")
    @Schema(description = "部门ID")
    private Long id;

    @Schema(description = "父部门ID")
    private Long parentId;

    @NotBlank(message = "部门名称不能为空")
    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "显示排序")
    private Integer sort;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
