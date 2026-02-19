package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 部门查询请求
 */
@Data
@Schema(description = "部门查询请求")
public class SysDeptQueryDTO {

    @Schema(description = "部门名称(模糊)")
    private String deptName;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
