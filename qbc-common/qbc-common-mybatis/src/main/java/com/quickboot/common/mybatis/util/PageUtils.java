package com.quickboot.common.mybatis.util;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.quickboot.common.core.domain.PageQuery;

/**
 * 分页工具类
 */
public class PageUtils {

    private PageUtils() {
    }

    /**
     * 将 PageQuery 转换为 MyBatis-Plus Page 对象
     */
    public static <T> Page<T> toPage(PageQuery query) {
        return new Page<>(query.getPageNum(), query.getPageSize());
    }
}
