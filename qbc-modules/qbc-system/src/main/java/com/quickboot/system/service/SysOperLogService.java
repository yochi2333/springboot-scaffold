package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.SysOperLogQueryDTO;
import com.quickboot.system.entity.SysOperLog;
import com.quickboot.system.vo.SysOperLogVO;

/**
 * 操作日志服务接口
 */
public interface SysOperLogService extends IService<SysOperLog> {

    /** 异步保存操作日志 */
    void asyncSaveLog(SysOperLog operLog);

    /** 分页查询操作日志 */
    PageResult<SysOperLogVO> pageOperLogs(SysOperLogQueryDTO dto);

    /** 清空操作日志 */
    void cleanOperLog();

    /** 删除操作日志 */
    void deleteOperLog(Long id);
}
