package com.quickboot.api.system.factory;

import com.quickboot.api.system.RemoteUserService;
import com.quickboot.api.system.domain.LoginUser;
import com.quickboot.common.core.domain.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 用户远程服务降级工厂
 */
@Slf4j
@Component
public class RemoteUserFallbackFactory implements FallbackFactory<RemoteUserService> {

    @Override
    public RemoteUserService create(Throwable cause) {
        log.error("用户远程服务调用失败: {}", cause.getMessage());
        return new RemoteUserService() {
            @Override
            public R<LoginUser> getUserInfoByUsername(String username) {
                return R.fail("获取用户信息失败: " + cause.getMessage());
            }

            @Override
            public R<List<String>> getUserPermissions(Long userId) {
                return R.fail("获取用户权限失败: " + cause.getMessage());
            }

            @Override
            public R<List<String>> getUserRoles(Long userId) {
                return R.fail("获取用户角色失败: " + cause.getMessage());
            }
        };
    }
}
