package com.quickboot.system.dto;

import com.quickboot.common.core.domain.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 参数配置查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "参数配置查询请求")
public class SysConfigQueryDTO extends PageQuery {

    @Schema(description = "参数名称(模糊)")
    private String configName;

    @Schema(description = "参数键名(模糊)")
    private String configKey;

    @Schema(description = "系统内置: Y=是, N=否")
    private String configType;
}
