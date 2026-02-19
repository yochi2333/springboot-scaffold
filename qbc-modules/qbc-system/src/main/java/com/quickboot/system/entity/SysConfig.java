package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.quickboot.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 参数配置实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_config")
public class SysConfig extends BaseEntity {

    /** 参数名称 */
    private String configName;

    /** 参数键名（唯一） */
    private String configKey;

    /** 参数键值 */
    private String configValue;

    /** 系统内置: Y=是, N=否 */
    private String configType;

    /** 备注 */
    private String remark;
}
