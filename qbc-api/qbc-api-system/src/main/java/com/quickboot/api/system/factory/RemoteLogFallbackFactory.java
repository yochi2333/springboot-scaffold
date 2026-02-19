package com.quickboot.api.system.factory;

import com.quickboot.api.system.RemoteLogService;
import com.quickboot.api.system.domain.SysLoginLogDTO;
import com.quickboot.api.system.domain.SysOperLogDTO;
import com.quickboot.common.core.domain.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * 日志远程服务降级工厂
 */
@Slf4j
@Component
public class RemoteLogFallbackFactory implements FallbackFactory<RemoteLogService> {

    @Override
    public RemoteLogService create(Throwable cause) {
        log.error("日志远程服务调用失败: {}", cause.getMessage());
        return new RemoteLogService() {
            @Override
            public R<Void> insertOperLog(SysOperLogDTO dto) {
                return R.fail("保存操作日志失败: " + cause.getMessage());
            }

            @Override
            public R<Void> insertLoginLog(SysLoginLogDTO dto) {
                return R.fail("保存登录日志失败: " + cause.getMessage());
            }
        };
    }
}
