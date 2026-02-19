package com.quickboot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.dto.SysLoginLogQueryDTO;
import com.quickboot.system.entity.SysLoginLog;
import com.quickboot.system.mapper.SysLoginLogMapper;
import com.quickboot.system.service.SysLoginLogService;
import com.quickboot.system.vo.SysLoginLogVO;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志服务实现
 */
@Service
public class SysLoginLogServiceImpl extends ServiceImpl<SysLoginLogMapper, SysLoginLog>
        implements SysLoginLogService {

    @Async("logExecutor")
    @Override
    public void asyncRecordLogin(String username, String ip, String userAgent, Integer status, String msg) {
        SysLoginLog loginLog = new SysLoginLog();
        loginLog.setUsername(username);
        loginLog.setIp(ip);
        loginLog.setStatus(status);
        loginLog.setMsg(msg);
        loginLog.setLoginTime(LocalDateTime.now());

        // 解析浏览器和操作系统
        if (StrUtil.isNotBlank(userAgent)) {
            UserAgent ua = UserAgentUtil.parse(userAgent);
            loginLog.setBrowser(ua.getBrowser().getName());
            loginLog.setOs(ua.getOs().getName());
        }

        save(loginLog);
    }

    @Override
    public PageResult<SysLoginLogVO> pageLoginLogs(SysLoginLogQueryDTO dto) {
        Page<SysLoginLog> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getUsername()), SysLoginLog::getUsername, dto.getUsername())
                .like(StrUtil.isNotBlank(dto.getIp()), SysLoginLog::getIp, dto.getIp())
                .eq(dto.getStatus() != null, SysLoginLog::getStatus, dto.getStatus())
                .ge(dto.getBeginTime() != null, SysLoginLog::getLoginTime, dto.getBeginTime())
                .le(dto.getEndTime() != null, SysLoginLog::getLoginTime, dto.getEndTime())
                .orderByDesc(SysLoginLog::getLoginTime)
                .page(PageUtils.toPage(dto));

        List<SysLoginLogVO> voList = BeanUtil.copyToList(page.getRecords(), SysLoginLogVO.class);
        return new PageResult<>(page.getTotal(), voList);
    }

    @Override
    public void cleanLoginLog() {
        baseMapper.delete(null);
    }

    @Override
    public void deleteLoginLog(Long id) {
        removeById(id);
    }
}
