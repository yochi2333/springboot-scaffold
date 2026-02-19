package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.quickboot.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 部门实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_dept")
public class SysDept extends BaseEntity {

    /** 父部门ID */
    private Long parentId;

    /** 祖级路径（如 0,100,200） */
    private String ancestors;

    /** 部门名称 */
    private String deptName;

    /** 显示排序 */
    private Integer sort;

    /** 状态: 0=禁用, 1=启用 */
    private Integer status;
}
