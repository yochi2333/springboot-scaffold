package com.quickboot.gen.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.quickboot.gen.domain.ColumnInfo;
import com.quickboot.gen.domain.GenConfig;
import com.quickboot.gen.domain.TableInfo;
import com.quickboot.gen.service.GenService;
import com.quickboot.gen.util.GenUtils;
import com.quickboot.gen.util.VelocityUtils;
import com.quickboot.gen.vo.GenPreviewVO;
import com.quickboot.gen.vo.TableInfoVO;
import com.quickboot.gen.mapper.GenMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 代码生成服务实现
 */
@Service
@RequiredArgsConstructor
public class GenServiceImpl implements GenService {

    private final GenMapper genMapper;

    @Value("${spring.datasource.url:}")
    private String datasourceUrl;

    @Override
    public List<TableInfoVO> listTables(String tableName) {
        String dbName = extractDbName();
        List<TableInfo> tables = genMapper.selectTableList(tableName, dbName);
        return BeanUtil.copyToList(tables, TableInfoVO.class);
    }

    @Override
    public List<GenPreviewVO> previewCode(String tableName) {
        GenConfig config = buildGenConfig(tableName);
        Map<String, String> codeMap = VelocityUtils.renderTemplates(config);

        List<GenPreviewVO> previews = new ArrayList<>();
        codeMap.forEach((filePath, content) -> {
            GenPreviewVO preview = new GenPreviewVO();
            preview.setFilePath(filePath);
            preview.setFileName(filePath.substring(filePath.lastIndexOf('/') + 1));
            preview.setContent(content);
            previews.add(preview);
        });
        return previews;
    }

    @Override
    public byte[] downloadCode(String tableName) {
        GenConfig config = buildGenConfig(tableName);
        Map<String, String> codeMap = VelocityUtils.renderTemplates(config);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ZipOutputStream zos = new ZipOutputStream(baos)) {
            for (Map.Entry<String, String> entry : codeMap.entrySet()) {
                zos.putNextEntry(new ZipEntry(entry.getKey()));
                zos.write(entry.getValue().getBytes(StandardCharsets.UTF_8));
                zos.closeEntry();
            }
            zos.finish();
            return baos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("生成代码ZIP失败", e);
        }
    }

    /**
     * 构建代码生成配置
     */
    private GenConfig buildGenConfig(String tableName) {
        String dbName = extractDbName();
        List<ColumnInfo> columns = genMapper.selectColumnsByTableName(tableName, dbName);
        columns.forEach(GenUtils::processColumn);

        // 查询表注释
        List<TableInfo> tables = genMapper.selectTableList(tableName, dbName);
        String tableComment = "";
        for (TableInfo t : tables) {
            if (tableName.equals(t.getTableName())) {
                tableComment = t.getTableComment();
                break;
            }
        }

        GenConfig config = new GenConfig();
        config.setTableName(tableName);
        config.setTableComment(tableComment);
        config.setClassName(GenUtils.tableNameToClassName(tableName));
        config.setClassNameLower(GenUtils.classNameToLower(config.getClassName()));
        config.setColumns(columns);

        // 查找主键列
        for (ColumnInfo column : columns) {
            if (column.isPk()) {
                config.setPkColumn(column);
                break;
            }
        }
        // 如果没有主键，取第一列
        if (config.getPkColumn() == null && !columns.isEmpty()) {
            config.setPkColumn(columns.get(0));
        }

        return config;
    }

    /**
     * 从数据源URL中提取数据库名
     */
    private String extractDbName() {
        // jdbc:mysql://localhost:3306/scaffold_db?...
        String url = datasourceUrl;
        int idx = url.indexOf('?');
        if (idx > 0) {
            url = url.substring(0, idx);
        }
        return url.substring(url.lastIndexOf('/') + 1);
    }
}
