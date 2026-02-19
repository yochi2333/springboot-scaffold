package com.quickboot.gen.domain;

import lombok.Data;

/**
 * 列信息
 */
@Data
public class ColumnInfo {

    /** 列名 */
    private String columnName;

    /** 列类型 */
    private String dataType;

    /** 列注释 */
    private String columnComment;

    /** 列键类型（PRI=主键） */
    private String columnKey;

    /** 额外信息（auto_increment） */
    private String extra;

    /** 是否允许NULL */
    private String isNullable;

    // 以下为Java转换后的属性
    /** Java属性名（驼峰） */
    private String javaField;

    /** Java类型 */
    private String javaType;

    /** 是否主键 */
    private boolean pk;
}
