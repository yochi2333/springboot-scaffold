package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.quickboot.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 字典类型实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_dict_type")
public class SysDictType extends BaseEntity {

    /** 字典名称 */
    private String dictName;

    /** 字典类型（唯一） */
    private String dictType;

    /** 状态: 0=禁用, 1=启用 */
    private Integer status;

    /** 备注 */
    private String remark;
}
