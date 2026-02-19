package com.quickboot.api.system;

import com.quickboot.api.system.domain.SysLoginLogDTO;
import com.quickboot.api.system.domain.SysOperLogDTO;
import com.quickboot.api.system.factory.RemoteLogFallbackFactory;
import com.quickboot.common.core.constant.ServiceNameConstants;
import com.quickboot.common.core.domain.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 日志远程服务接口
 */
@FeignClient(contextId = "remoteLogService",
        value = ServiceNameConstants.SYSTEM_SERVICE,
        fallbackFactory = RemoteLogFallbackFactory.class)
public interface RemoteLogService {

    /** 保存操作日志 */
    @PostMapping("/inner/log/oper")
    R<Void> insertOperLog(@RequestBody SysOperLogDTO dto);

    /** 保存登录日志 */
    @PostMapping("/inner/log/login")
    R<Void> insertLoginLog(@RequestBody SysLoginLogDTO dto);
}
