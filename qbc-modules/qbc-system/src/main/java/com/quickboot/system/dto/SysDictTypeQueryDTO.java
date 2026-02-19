package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 字典类型查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "字典类型查询请求")
public class SysDictTypeQueryDTO extends PageQuery {

    @Schema(description = "字典名称(模糊)")
    private String dictName;

    @Schema(description = "字典类型(模糊)")
    private String dictType;

    @Schema(description = "状态: 0=禁用, 1=启用")
    private Integer status;
}
