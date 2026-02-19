package com.quickboot.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 菜单查询请求
 */
@Data
@Schema(description = "菜单查询请求")
public class SysMenuQueryDTO {

    @Schema(description = "菜单名称(模糊)")
    private String menuName;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
