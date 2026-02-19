package com.quickboot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.dto.SysOperLogQueryDTO;
import com.quickboot.system.entity.SysOperLog;
import com.quickboot.system.mapper.SysOperLogMapper;
import com.quickboot.system.service.SysOperLogService;
import com.quickboot.system.vo.SysOperLogVO;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 操作日志服务实现
 */
@Service
public class SysOperLogServiceImpl extends ServiceImpl<SysOperLogMapper, SysOperLog>
        implements SysOperLogService {

    @Async("logExecutor")
    @Override
    public void asyncSaveLog(SysOperLog operLog) {
        save(operLog);
    }

    @Override
    public PageResult<SysOperLogVO> pageOperLogs(SysOperLogQueryDTO dto) {
        Page<SysOperLog> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getTitle()), SysOperLog::getTitle, dto.getTitle())
                .eq(StrUtil.isNotBlank(dto.getOperType()), SysOperLog::getOperType, dto.getOperType())
                .eq(dto.getStatus() != null, SysOperLog::getStatus, dto.getStatus())
                .ge(dto.getBeginTime() != null, SysOperLog::getOperTime, dto.getBeginTime())
                .le(dto.getEndTime() != null, SysOperLog::getOperTime, dto.getEndTime())
                .orderByDesc(SysOperLog::getOperTime)
                .page(PageUtils.toPage(dto));

        List<SysOperLogVO> voList = BeanUtil.copyToList(page.getRecords(), SysOperLogVO.class);
        return new PageResult<>(page.getTotal(), voList);
    }

    @Override
    public void cleanOperLog() {
        baseMapper.delete(null);
    }

    @Override
    public void deleteOperLog(Long id) {
        removeById(id);
    }
}
