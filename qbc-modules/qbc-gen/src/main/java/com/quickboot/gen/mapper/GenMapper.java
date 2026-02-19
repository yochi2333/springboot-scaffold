package com.quickboot.gen.mapper;

import com.quickboot.gen.domain.ColumnInfo;
import com.quickboot.gen.domain.TableInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 代码生成 Mapper
 */
public interface GenMapper {

    /**
     * 查询数据库表列表
     */
    List<TableInfo> selectTableList(@Param("tableName") String tableName, @Param("dbName") String dbName);

    /**
     * 查询表的列信息
     */
    List<ColumnInfo> selectColumnsByTableName(@Param("tableName") String tableName, @Param("dbName") String dbName);
}
