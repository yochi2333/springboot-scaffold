package com.quickboot.gen.domain;

import lombok.Data;

/**
 * 表信息
 */
@Data
public class TableInfo {

    /** 表名 */
    private String tableName;

    /** 表注释 */
    private String tableComment;

    /** 创建时间 */
    private String createTime;
}
