package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.quickboot.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 菜单权限实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_menu")
public class SysMenu extends BaseEntity {

    /** 父菜单ID */
    private Long parentId;

    /** 菜单名称 */
    private String menuName;

    /** 菜单类型（D=目录, M=菜单, B=按钮） */
    private String menuType;

    /** 显示排序 */
    private Integer sort;

    /** 路由地址 */
    private String path;

    /** 组件路径 */
    private String component;

    /** 权限标识 */
    private String permission;

    /** 菜单图标 */
    private String icon;

    /** 状态: 0=禁用, 1=启用 */
    private Integer status;
}
