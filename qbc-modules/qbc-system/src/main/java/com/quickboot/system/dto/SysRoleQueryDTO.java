package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "角色查询请求")
public class SysRoleQueryDTO extends PageQuery {

    @Schema(description = "角色名称(模糊)")
    private String roleName;

    @Schema(description = "角色权限字符(模糊)")
    private String roleKey;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
