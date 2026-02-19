package com.quickboot.gen.util;

import cn.hutool.core.util.StrUtil;
import com.quickboot.gen.domain.ColumnInfo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 代码生成工具类
 */
public class GenUtils {

    private GenUtils() {
    }

    /** 需要导入的Java类型 */
    private static final Set<String> IMPORT_TYPES = new HashSet<>(Arrays.asList(
            "BigDecimal", "LocalDateTime", "LocalDate", "LocalTime"
    ));

    /**
     * 表名转类名（大驼峰）
     * sys_user -> SysUser
     */
    public static String tableNameToClassName(String tableName) {
        return StrUtil.upperFirst(StrUtil.toCamelCase(tableName));
    }

    /**
     * 类名转小驼峰
     * SysUser -> sysUser
     */
    public static String classNameToLower(String className) {
        return StrUtil.lowerFirst(className);
    }

    /**
     * 列名转Java属性名（小驼峰）
     * user_name -> userName
     */
    public static String columnNameToJavaField(String columnName) {
        return StrUtil.toCamelCase(columnName);
    }

    /**
     * DB类型转Java类型
     */
    public static String dbTypeToJavaType(String dbType) {
        String type = dbType.toLowerCase();
        if (type.contains("bigint")) {
            return "Long";
        }
        if (type.contains("int") || type.contains("tinyint") || type.contains("smallint")) {
            return "Integer";
        }
        if (type.contains("decimal") || type.contains("numeric")) {
            return "BigDecimal";
        }
        if (type.contains("float")) {
            return "Float";
        }
        if (type.contains("double")) {
            return "Double";
        }
        if (type.contains("datetime") || type.contains("timestamp")) {
            return "LocalDateTime";
        }
        if (type.contains("date")) {
            return "LocalDate";
        }
        if (type.contains("time")) {
            return "LocalTime";
        }
        if (type.contains("bit") || type.contains("boolean")) {
            return "Boolean";
        }
        return "String";
    }

    /**
     * 处理列信息
     */
    public static void processColumn(ColumnInfo column) {
        column.setJavaField(columnNameToJavaField(column.getColumnName()));
        column.setJavaType(dbTypeToJavaType(column.getDataType()));
        column.setPk("PRI".equalsIgnoreCase(column.getColumnKey()));
    }

    /**
     * 获取需要导入的Java类型
     */
    public static Set<String> getImportTypes(java.util.List<ColumnInfo> columns) {
        Set<String> imports = new HashSet<>();
        for (ColumnInfo column : columns) {
            if ("BigDecimal".equals(column.getJavaType())) {
                imports.add("java.math.BigDecimal");
            } else if ("LocalDateTime".equals(column.getJavaType())) {
                imports.add("java.time.LocalDateTime");
            } else if ("LocalDate".equals(column.getJavaType())) {
                imports.add("java.time.LocalDate");
            } else if ("LocalTime".equals(column.getJavaType())) {
                imports.add("java.time.LocalTime");
            }
        }
        return imports;
    }
}
