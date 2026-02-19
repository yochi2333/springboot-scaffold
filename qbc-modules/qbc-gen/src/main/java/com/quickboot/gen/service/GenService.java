package com.quickboot.gen.service;

import com.quickboot.gen.vo.GenPreviewVO;
import com.quickboot.gen.vo.TableInfoVO;

import java.util.List;

/**
 * 代码生成服务接口
 */
public interface GenService {

    /** 查询数据库表列表 */
    List<TableInfoVO> listTables(String tableName);

    /** 预览生成代码 */
    List<GenPreviewVO> previewCode(String tableName);

    /** 下载生成代码（返回ZIP字节数组） */
    byte[] downloadCode(String tableName);
}
