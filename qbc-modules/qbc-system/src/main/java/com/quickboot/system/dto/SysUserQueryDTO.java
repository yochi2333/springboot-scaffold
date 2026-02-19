package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "用户查询请求")
public class SysUserQueryDTO extends PageQuery {

    @Schema(description = "用户名(模糊)")
    private String username;

    @Schema(description = "昵称(模糊)")
    private String nickname;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
