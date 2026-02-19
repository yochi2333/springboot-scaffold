package com.quickboot.api.system;

import com.quickboot.api.system.domain.LoginUser;
import com.quickboot.api.system.factory.RemoteUserFallbackFactory;
import com.quickboot.common.core.constant.ServiceNameConstants;
import com.quickboot.common.core.domain.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * 用户远程服务接口
 */
@FeignClient(contextId = "remoteUserService",
        value = ServiceNameConstants.SYSTEM_SERVICE,
        fallbackFactory = RemoteUserFallbackFactory.class)
public interface RemoteUserService {

    /** 根据用户名查询用户信息（含密码，用于认证） */
    @GetMapping("/inner/user/info/{username}")
    R<LoginUser> getUserInfoByUsername(@PathVariable("username") String username);

    /** 根据用户ID查询权限列表 */
    @GetMapping("/inner/user/permissions/{userId}")
    R<List<String>> getUserPermissions(@PathVariable("userId") Long userId);

    /** 根据用户ID查询角色列表 */
    @GetMapping("/inner/user/roles/{userId}")
    R<List<String>> getUserRoles(@PathVariable("userId") Long userId);
}
