package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 创建部门请求
 */
@Data
@Schema(description = "创建部门请求")
public class SysDeptCreateDTO {

    @Schema(description = "父部门ID（顶级为0）")
    @NotNull(message = "父部门ID不能为空")
    private Long parentId;

    @NotBlank(message = "部门名称不能为空")
    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "显示排序")
    private Integer sort;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
