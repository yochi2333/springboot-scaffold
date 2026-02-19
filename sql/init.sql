-- 创建数据库
CREATE DATABASE IF NOT EXISTS quickboot_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE quickboot_db;

-- 系统用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
    `id`          BIGINT       NOT NULL COMMENT '主键ID',
    `username`    VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`    VARCHAR(100) NOT NULL COMMENT '密码(加密)',
    `nickname`    VARCHAR(50)           COMMENT '昵称',
    `email`       VARCHAR(100)          COMMENT '邮箱',
    `phone`       VARCHAR(20)           COMMENT '手机号',
    `avatar`      VARCHAR(255)          COMMENT '头像URL',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    `dept_id`     BIGINT                COMMENT '部门ID',
    `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time` DATETIME     NOT NULL COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 部门表
CREATE TABLE IF NOT EXISTS `sys_dept` (
    `id`          BIGINT       NOT NULL COMMENT '部门ID',
    `parent_id`   BIGINT       NOT NULL DEFAULT 0 COMMENT '父部门ID',
    `ancestors`   VARCHAR(500)          COMMENT '祖级路径',
    `dept_name`   VARCHAR(50)  NOT NULL COMMENT '部门名称',
    `sort`        INT          NOT NULL DEFAULT 0 COMMENT '显示排序',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time` DATETIME     NOT NULL COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门表';

-- 角色表
CREATE TABLE IF NOT EXISTS `sys_role` (
    `id`          BIGINT       NOT NULL COMMENT '角色ID',
    `role_name`   VARCHAR(50)  NOT NULL COMMENT '角色名称',
    `role_key`    VARCHAR(100) NOT NULL COMMENT '角色权限字符',
    `sort`        INT          NOT NULL DEFAULT 0 COMMENT '显示排序',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time` DATETIME     NOT NULL COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- 菜单权限表
CREATE TABLE IF NOT EXISTS `sys_menu` (
    `id`          BIGINT       NOT NULL COMMENT '菜单ID',
    `parent_id`   BIGINT       NOT NULL DEFAULT 0 COMMENT '父菜单ID',
    `menu_name`   VARCHAR(50)  NOT NULL COMMENT '菜单名称',
    `menu_type`   CHAR(1)      NOT NULL COMMENT '菜单类型（D=目录, M=菜单, B=按钮）',
    `sort`        INT          NOT NULL DEFAULT 0 COMMENT '显示排序',
    `path`        VARCHAR(200)          COMMENT '路由地址',
    `component`   VARCHAR(255)          COMMENT '组件路径',
    `permission`  VARCHAR(100)          COMMENT '权限标识',
    `icon`        VARCHAR(100)          COMMENT '菜单图标',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time` DATETIME     NOT NULL COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单权限表';

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS `sys_user_role` (
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `role_id` BIGINT NOT NULL COMMENT '角色ID',
    PRIMARY KEY (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- 角色菜单关联表
CREATE TABLE IF NOT EXISTS `sys_role_menu` (
    `role_id` BIGINT NOT NULL COMMENT '角色ID',
    `menu_id` BIGINT NOT NULL COMMENT '菜单ID',
    PRIMARY KEY (`role_id`, `menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

-- 操作日志表
CREATE TABLE IF NOT EXISTS `sys_oper_log` (
    `id`             BIGINT        NOT NULL COMMENT '日志ID',
    `title`          VARCHAR(50)            COMMENT '操作模块',
    `oper_type`      VARCHAR(20)            COMMENT '操作类型',
    `method`         VARCHAR(200)           COMMENT '请求方法',
    `url`            VARCHAR(500)           COMMENT '请求URL',
    `request_method` VARCHAR(10)            COMMENT '请求方式',
    `param`          TEXT                   COMMENT '请求参数',
    `result`         TEXT                   COMMENT '返回结果',
    `ip`             VARCHAR(50)            COMMENT '操作人IP',
    `status`         TINYINT                COMMENT '操作状态: 0=失败, 1=成功',
    `error_msg`      TEXT                   COMMENT '错误信息',
    `cost_time`      BIGINT                 COMMENT '耗时（毫秒）',
    `oper_user_id`   BIGINT                 COMMENT '操作人ID',
    `oper_time`      DATETIME               COMMENT '操作时间',
    PRIMARY KEY (`id`),
    KEY `idx_oper_time` (`oper_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- 登录日志表
CREATE TABLE IF NOT EXISTS `sys_login_log` (
    `id`         BIGINT       NOT NULL COMMENT '日志ID',
    `username`   VARCHAR(50)           COMMENT '登录用户名',
    `ip`         VARCHAR(50)           COMMENT '登录IP',
    `browser`    VARCHAR(50)           COMMENT '浏览器',
    `os`         VARCHAR(50)           COMMENT '操作系统',
    `status`     TINYINT               COMMENT '登录状态: 0=失败, 1=成功',
    `msg`        VARCHAR(255)          COMMENT '提示消息',
    `login_time` DATETIME              COMMENT '登录时间',
    PRIMARY KEY (`id`),
    KEY `idx_login_time` (`login_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='登录日志表';

-- 字典类型表
CREATE TABLE IF NOT EXISTS `sys_dict_type` (
    `id`          BIGINT       NOT NULL COMMENT '字典类型ID',
    `dict_name`   VARCHAR(100) NOT NULL COMMENT '字典名称',
    `dict_type`   VARCHAR(100) NOT NULL COMMENT '字典类型',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    `remark`      VARCHAR(500)          COMMENT '备注',
    `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time` DATETIME     NOT NULL COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_dict_type` (`dict_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典类型表';

-- 字典数据表
CREATE TABLE IF NOT EXISTS `sys_dict_data` (
    `id`          BIGINT       NOT NULL COMMENT '字典数据ID',
    `dict_type`   VARCHAR(100) NOT NULL COMMENT '字典类型',
    `dict_label`  VARCHAR(100) NOT NULL COMMENT '字典标签',
    `dict_value`  VARCHAR(100) NOT NULL COMMENT '字典键值',
    `sort`        INT          NOT NULL DEFAULT 0 COMMENT '显示排序',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    `remark`      VARCHAR(500)          COMMENT '备注',
    `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time` DATETIME     NOT NULL COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典数据表';

-- 参数配置表
CREATE TABLE IF NOT EXISTS `sys_config` (
    `id`           BIGINT       NOT NULL COMMENT '配置ID',
    `config_name`  VARCHAR(100) NOT NULL COMMENT '参数名称',
    `config_key`   VARCHAR(100) NOT NULL COMMENT '参数键名',
    `config_value` VARCHAR(500) NOT NULL COMMENT '参数键值',
    `config_type`  CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '系统内置: Y=是, N=否',
    `remark`       VARCHAR(500)          COMMENT '备注',
    `is_deleted`   TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time`  DATETIME     NOT NULL COMMENT '创建时间',
    `update_time`  DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_config_key` (`config_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='参数配置表';

-- 通知公告表
CREATE TABLE IF NOT EXISTS `sys_notice` (
    `id`             BIGINT       NOT NULL COMMENT '公告ID',
    `notice_title`   VARCHAR(50)  NOT NULL COMMENT '公告标题',
    `notice_type`    CHAR(1)      NOT NULL COMMENT '公告类型: 1=通知, 2=公告',
    `notice_content` TEXT                  COMMENT '公告内容',
    `status`         TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=关闭, 1=正常',
    `create_by`      VARCHAR(50)           COMMENT '创建者',
    `is_deleted`     TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0=未删, 1=已删',
    `create_time`    DATETIME     NOT NULL COMMENT '创建时间',
    `update_time`    DATETIME     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知公告表';

-- ===================== 初始数据 =====================

-- 插入默认管理员（密码: admin123）
INSERT IGNORE INTO `sys_user` (`id`, `username`, `password`, `nickname`, `status`, `dept_id`, `is_deleted`, `create_time`, `update_time`)
VALUES (1, 'admin', '$2a$10$EqKcp1WFKVQISheBxnFOheYMKMuiEPOBGYFBEglVPOKJlFHNyZMKK', '管理员', 1, 100, 0, NOW(), NOW());

-- 初始化部门
INSERT IGNORE INTO `sys_dept` (`id`, `parent_id`, `ancestors`, `dept_name`, `sort`, `status`, `is_deleted`, `create_time`, `update_time`)
VALUES (100, 0, '0', '总公司', 0, 1, 0, NOW(), NOW()),
       (101, 100, '0,100', '技术部', 1, 1, 0, NOW(), NOW()),
       (102, 100, '0,100', '运营部', 2, 1, 0, NOW(), NOW());

-- 初始化角色
INSERT IGNORE INTO `sys_role` (`id`, `role_name`, `role_key`, `sort`, `status`, `is_deleted`, `create_time`, `update_time`)
VALUES (1, '超级管理员', 'admin', 1, 1, 0, NOW(), NOW()),
       (2, '普通角色', 'common', 2, 1, 0, NOW(), NOW());

-- 初始化菜单（系统管理）
INSERT IGNORE INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `sort`, `path`, `component`, `permission`, `icon`, `status`, `is_deleted`, `create_time`, `update_time`) VALUES
-- 系统管理目录
(1, 0, '系统管理', 'D', 1, '/system', NULL, NULL, 'system', 1, 0, NOW(), NOW()),
  -- 用户管理
  (100, 1, '用户管理', 'M', 1, '/system/user', 'system/user/index', 'sys:user:query', 'user', 1, 0, NOW(), NOW()),
    (1001, 100, '用户新增', 'B', 1, NULL, NULL, 'sys:user:create', NULL, 1, 0, NOW(), NOW()),
    (1002, 100, '用户修改', 'B', 2, NULL, NULL, 'sys:user:update', NULL, 1, 0, NOW(), NOW()),
    (1003, 100, '用户删除', 'B', 3, NULL, NULL, 'sys:user:delete', NULL, 1, 0, NOW(), NOW()),
  -- 角色管理
  (101, 1, '角色管理', 'M', 2, '/system/role', 'system/role/index', 'sys:role:query', 'role', 1, 0, NOW(), NOW()),
    (1011, 101, '角色新增', 'B', 1, NULL, NULL, 'sys:role:create', NULL, 1, 0, NOW(), NOW()),
    (1012, 101, '角色修改', 'B', 2, NULL, NULL, 'sys:role:update', NULL, 1, 0, NOW(), NOW()),
    (1013, 101, '角色删除', 'B', 3, NULL, NULL, 'sys:role:delete', NULL, 1, 0, NOW(), NOW()),
    (1014, 101, '角色授权', 'B', 4, NULL, NULL, 'sys:role:grant', NULL, 1, 0, NOW(), NOW()),
  -- 菜单管理
  (102, 1, '菜单管理', 'M', 3, '/system/menu', 'system/menu/index', 'sys:menu:query', 'menu', 1, 0, NOW(), NOW()),
    (1021, 102, '菜单新增', 'B', 1, NULL, NULL, 'sys:menu:create', NULL, 1, 0, NOW(), NOW()),
    (1022, 102, '菜单修改', 'B', 2, NULL, NULL, 'sys:menu:update', NULL, 1, 0, NOW(), NOW()),
    (1023, 102, '菜单删除', 'B', 3, NULL, NULL, 'sys:menu:delete', NULL, 1, 0, NOW(), NOW()),
  -- 部门管理
  (103, 1, '部门管理', 'M', 4, '/system/dept', 'system/dept/index', 'sys:dept:query', 'dept', 1, 0, NOW(), NOW()),
    (1031, 103, '部门新增', 'B', 1, NULL, NULL, 'sys:dept:create', NULL, 1, 0, NOW(), NOW()),
    (1032, 103, '部门修改', 'B', 2, NULL, NULL, 'sys:dept:update', NULL, 1, 0, NOW(), NOW()),
    (1033, 103, '部门删除', 'B', 3, NULL, NULL, 'sys:dept:delete', NULL, 1, 0, NOW(), NOW()),
  -- 字典管理
  (104, 1, '字典管理', 'M', 5, '/system/dict', 'system/dict/index', 'sys:dict:query', 'dict', 1, 0, NOW(), NOW()),
    (1041, 104, '字典新增', 'B', 1, NULL, NULL, 'sys:dict:create', NULL, 1, 0, NOW(), NOW()),
    (1042, 104, '字典修改', 'B', 2, NULL, NULL, 'sys:dict:update', NULL, 1, 0, NOW(), NOW()),
    (1043, 104, '字典删除', 'B', 3, NULL, NULL, 'sys:dict:delete', NULL, 1, 0, NOW(), NOW()),
  -- 参数配置
  (105, 1, '参数配置', 'M', 6, '/system/config', 'system/config/index', 'sys:config:query', 'config', 1, 0, NOW(), NOW()),
    (1051, 105, '配置新增', 'B', 1, NULL, NULL, 'sys:config:create', NULL, 1, 0, NOW(), NOW()),
    (1052, 105, '配置修改', 'B', 2, NULL, NULL, 'sys:config:update', NULL, 1, 0, NOW(), NOW()),
    (1053, 105, '配置删除', 'B', 3, NULL, NULL, 'sys:config:delete', NULL, 1, 0, NOW(), NOW()),
  -- 通知公告
  (106, 1, '通知公告', 'M', 7, '/system/notice', 'system/notice/index', 'sys:notice:query', 'notice', 1, 0, NOW(), NOW()),
    (1061, 106, '公告新增', 'B', 1, NULL, NULL, 'sys:notice:create', NULL, 1, 0, NOW(), NOW()),
    (1062, 106, '公告修改', 'B', 2, NULL, NULL, 'sys:notice:update', NULL, 1, 0, NOW(), NOW()),
    (1063, 106, '公告删除', 'B', 3, NULL, NULL, 'sys:notice:delete', NULL, 1, 0, NOW(), NOW()),

-- 系统监控目录
(2, 0, '系统监控', 'D', 2, '/monitor', NULL, NULL, 'monitor', 1, 0, NOW(), NOW()),
  (200, 2, '操作日志', 'M', 1, '/monitor/operlog', 'monitor/operlog/index', 'monitor:operlog:query', 'log', 1, 0, NOW(), NOW()),
    (2001, 200, '日志删除', 'B', 1, NULL, NULL, 'monitor:operlog:delete', NULL, 1, 0, NOW(), NOW()),
  (201, 2, '登录日志', 'M', 2, '/monitor/loginlog', 'monitor/loginlog/index', 'monitor:loginlog:query', 'logininfor', 1, 0, NOW(), NOW()),
    (2011, 201, '日志删除', 'B', 1, NULL, NULL, 'monitor:loginlog:delete', NULL, 1, 0, NOW(), NOW()),
  (202, 2, '在线用户', 'M', 3, '/monitor/online', 'monitor/online/index', 'monitor:online:query', 'online', 1, 0, NOW(), NOW()),
    (2021, 202, '强退用户', 'B', 1, NULL, NULL, 'monitor:online:forceLogout', NULL, 1, 0, NOW(), NOW()),
  (203, 2, '服务器监控', 'M', 4, '/monitor/server', 'monitor/server/index', 'monitor:server:query', 'server', 1, 0, NOW(), NOW()),

-- 系统工具目录
(3, 0, '系统工具', 'D', 3, '/tool', NULL, NULL, 'tool', 1, 0, NOW(), NOW()),
  (300, 3, '代码生成', 'M', 1, '/tool/gen', 'tool/gen/index', 'tool:gen:query', 'code', 1, 0, NOW(), NOW()),
    (3001, 300, '代码下载', 'B', 1, NULL, NULL, 'tool:gen:download', NULL, 1, 0, NOW(), NOW());

-- 管理员角色关联（admin拥有admin角色）
INSERT IGNORE INTO `sys_user_role` (`user_id`, `role_id`) VALUES (1, 1);

-- 初始化字典类型
INSERT IGNORE INTO `sys_dict_type` (`id`, `dict_name`, `dict_type`, `status`, `remark`, `is_deleted`, `create_time`, `update_time`) VALUES
(1, '系统状态', 'sys_status', 1, '系统通用状态', 0, NOW(), NOW()),
(2, '性别', 'sys_gender', 1, '用户性别', 0, NOW(), NOW()),
(3, '通知类型', 'sys_notice_type', 1, '通知公告类型', 0, NOW(), NOW());

-- 初始化字典数据
INSERT IGNORE INTO `sys_dict_data` (`id`, `dict_type`, `dict_label`, `dict_value`, `sort`, `status`, `remark`, `is_deleted`, `create_time`, `update_time`) VALUES
(1, 'sys_status', '启用', '1', 1, 1, NULL, 0, NOW(), NOW()),
(2, 'sys_status', '禁用', '0', 2, 1, NULL, 0, NOW(), NOW()),
(3, 'sys_gender', '男', '0', 1, 1, NULL, 0, NOW(), NOW()),
(4, 'sys_gender', '女', '1', 2, 1, NULL, 0, NOW(), NOW()),
(5, 'sys_gender', '未知', '2', 3, 1, NULL, 0, NOW(), NOW()),
(6, 'sys_notice_type', '通知', '1', 1, 1, NULL, 0, NOW(), NOW()),
(7, 'sys_notice_type', '公告', '2', 2, 1, NULL, 0, NOW(), NOW());

-- 初始化系统配置
INSERT IGNORE INTO `sys_config` (`id`, `config_name`, `config_key`, `config_value`, `config_type`, `remark`, `is_deleted`, `create_time`, `update_time`) VALUES
(1, '用户初始密码', 'sys.user.initPassword', '123456', 'Y', '用户初始密码', 0, NOW(), NOW()),
(2, '账号自助-是否开启注册', 'sys.account.registerUser', 'true', 'Y', '是否开启注册功能', 0, NOW(), NOW());

-- 系统文件表
CREATE TABLE IF NOT EXISTS `sys_file` (
    `id`          BIGINT        NOT NULL COMMENT '主键ID',
    `name`        VARCHAR(255)  NOT NULL COMMENT '原始文件名',
    `path`        VARCHAR(500)  NOT NULL COMMENT '存储路径',
    `url`         VARCHAR(500)  DEFAULT NULL COMMENT '访问URL',
    `size`        BIGINT        DEFAULT NULL COMMENT '文件大小(字节)',
    `type`        VARCHAR(100)  DEFAULT NULL COMMENT 'MIME类型',
    `storage`     VARCHAR(20)   NOT NULL DEFAULT 'local' COMMENT '存储方式(local/minio)',
    `create_by`   VARCHAR(64)   DEFAULT NULL COMMENT '上传人',
    `create_time` DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `deleted`     TINYINT       DEFAULT 0 COMMENT '删除标志(0存在 1删除)',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统文件';
