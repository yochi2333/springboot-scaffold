package com.quickboot.gen.domain;

import lombok.Data;

import java.util.List;

/**
 * 代码生成配置
 */
@Data
public class GenConfig {

    /** 包名 */
    private String packageName = "com.quickboot";

    /** 模块名 */
    private String moduleName;

    /** 作者 */
    private String author = "quickboot";

    /** 表名 */
    private String tableName;

    /** 表注释 */
    private String tableComment;

    /** 类名（大驼峰） */
    private String className;

    /** 类名（小驼峰） */
    private String classNameLower;

    /** 列信息 */
    private List<ColumnInfo> columns;

    /** 主键列 */
    private ColumnInfo pkColumn;
}
