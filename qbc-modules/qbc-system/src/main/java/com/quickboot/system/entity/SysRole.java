package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.quickboot.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class SysRole extends BaseEntity {

    /** 角色名称 */
    private String roleName;

    /** 角色权限字符 */
    private String roleKey;

    /** 显示排序 */
    private Integer sort;

    /** 状态: 0=禁用, 1=启用 */
    private Integer status;
}
