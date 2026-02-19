package com.quickboot.system.controller.inner;

import cn.hutool.core.bean.BeanUtil;
import com.quickboot.api.system.domain.SysLoginLogDTO;
import com.quickboot.api.system.domain.SysOperLogDTO;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.entity.SysOperLog;
import com.quickboot.system.service.SysLoginLogService;
import com.quickboot.system.service.SysOperLogService;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 内部接口 - 日志服务 (供其他服务通过 Feign 调用)
 */
@Hidden
@RestController
@RequestMapping("/inner/log")
public class InnerLogController {

    @Resource
    private SysOperLogService operLogService;
    @Resource
    private SysLoginLogService loginLogService;

    @PostMapping("/oper")
    public R<Void> insertOperLog(@RequestBody SysOperLogDTO dto) {
        SysOperLog entity = new SysOperLog();
        BeanUtil.copyProperties(dto, entity);
        operLogService.asyncSaveLog(entity);
        return R.ok();
    }

    @PostMapping("/login")
    public R<Void> insertLoginLog(@RequestBody SysLoginLogDTO dto) {
        loginLogService.asyncRecordLogin(
                dto.getUsername(), dto.getIp(), dto.getUserAgent(),
                dto.getStatus(), dto.getMsg());
        return R.ok();
    }
}
