package com.quickboot.common.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务异常枚举
 */
@Getter
@AllArgsConstructor
public enum BusinessExceptionEnum {

    SYSTEM_ERROR(500, "系统内部错误"),
    PARAM_ERROR(400, "参数校验失败"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),

    USER_NOT_FOUND(1001, "用户不存在"),
    USER_PASSWORD_ERROR(1002, "用户名或密码错误"),
    USER_DISABLED(1003, "用户已被禁用"),
    USERNAME_EXISTS(1004, "用户名已存在"),

    RATE_LIMIT_EXCEEDED(2001, "请求过于频繁，请稍后再试"),

    DEPT_NOT_FOUND(3001, "部门不存在"),
    DEPT_NAME_EXISTS(3002, "部门名称已存在"),
    DEPT_HAS_CHILDREN(3003, "存在下级部门，不允许删除"),
    DEPT_HAS_USERS(3004, "部门下存在用户，不允许删除"),

    ROLE_NOT_FOUND(4001, "角色不存在"),
    ROLE_NAME_EXISTS(4002, "角色名称已存在"),
    ROLE_KEY_EXISTS(4003, "角色权限字符已存在"),
    ROLE_HAS_USERS(4004, "角色已分配用户，不允许删除"),

    MENU_NOT_FOUND(5001, "菜单不存在"),
    MENU_NAME_EXISTS(5002, "菜单名称已存在"),
    MENU_HAS_CHILDREN(5003, "存在下级菜单，不允许删除"),

    DICT_TYPE_NOT_FOUND(6001, "字典类型不存在"),
    DICT_TYPE_EXISTS(6002, "字典类型已存在"),
    DICT_DATA_NOT_FOUND(6003, "字典数据不存在"),

    CONFIG_NOT_FOUND(7001, "参数配置不存在"),
    CONFIG_KEY_EXISTS(7002, "参数键名已存在"),
    NOTICE_NOT_FOUND(7003, "通知公告不存在"),
    ;

    private final int code;
    private final String msg;
}
