package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.SysLoginLogQueryDTO;
import com.quickboot.system.entity.SysLoginLog;
import com.quickboot.system.vo.SysLoginLogVO;

/**
 * 登录日志服务接口
 */
public interface SysLoginLogService extends IService<SysLoginLog> {

    /** 异步记录登录日志 */
    void asyncRecordLogin(String username, String ip, String userAgent, Integer status, String msg);

    /** 分页查询登录日志 */
    PageResult<SysLoginLogVO> pageLoginLogs(SysLoginLogQueryDTO dto);

    /** 清空登录日志 */
    void cleanLoginLog();

    /** 删除登录日志 */
    void deleteLoginLog(Long id);
}
