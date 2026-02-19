package com.quickboot.auth.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.quickboot.api.system.RemoteLogService;
import com.quickboot.api.system.RemoteUserService;
import com.quickboot.api.system.domain.LoginUser;
import com.quickboot.api.system.domain.SysLoginLogDTO;
import com.quickboot.auth.dto.LoginDTO;
import com.quickboot.auth.service.AuthService;
import com.quickboot.auth.vo.LoginVO;
import com.quickboot.common.core.domain.R;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 认证服务实现（微服务版：通过 Feign 调用用户服务）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final RemoteUserService remoteUserService;
    private final RemoteLogService remoteLogService;

    @Override
    public LoginVO login(LoginDTO dto) {
        // 1. 通过 Feign 远程查询用户
        R<LoginUser> result = remoteUserService.getUserInfoByUsername(dto.getUsername());
        if (result.isFail() || result.getData() == null) {
            recordLoginLog(dto.getUsername(), 0, "用户不存在");
            throw new BusinessException(BusinessExceptionEnum.USER_PASSWORD_ERROR);
        }
        LoginUser loginUser = result.getData();

        // 2. 校验密码
        if (!BCrypt.checkpw(dto.getPassword(), loginUser.getPassword())) {
            recordLoginLog(dto.getUsername(), 0, "密码错误");
            throw new BusinessException(BusinessExceptionEnum.USER_PASSWORD_ERROR);
        }

        // 3. 校验状态
        if (loginUser.getStatus() != null && loginUser.getStatus() == 0) {
            recordLoginLog(dto.getUsername(), 0, "用户已被禁用");
            throw new BusinessException(BusinessExceptionEnum.USER_DISABLED);
        }

        // 4. SA-Token 登录
        StpUtil.login(loginUser.getUserId());

        // 5. 将权限和角色存入 SA-Token Session (供其他服务 @SaCheckPermission 使用)
        StpUtil.getSession()
                .set("permissions", loginUser.getPermissions())
                .set("roles", loginUser.getRoles());

        // 6. 记录登录日志
        recordLoginLog(dto.getUsername(), 1, "登录成功");

        LoginVO vo = new LoginVO();
        vo.setToken(StpUtil.getTokenValue());
        return vo;
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }

    private void recordLoginLog(String username, Integer status, String msg) {
        try {
            SysLoginLogDTO logDTO = new SysLoginLogDTO();
            logDTO.setUsername(username);
            logDTO.setStatus(status);
            logDTO.setMsg(msg);
            remoteLogService.insertLoginLog(logDTO);
        } catch (Exception e) {
            log.error("记录登录日志失败", e);
        }
    }
}
