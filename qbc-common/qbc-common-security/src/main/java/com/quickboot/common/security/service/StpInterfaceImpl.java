package com.quickboot.common.security.service;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * SA-Token 权限认证接口实现
 * 从 SA-Token Session 中读取权限和角色（登录时存入）
 */
@Component
public class StpInterfaceImpl implements StpInterface {

    @Override
    @SuppressWarnings("unchecked")
    public List<String> getPermissionList(Object loginId, String loginType) {
        try {
            SaSession session = StpUtil.getSessionByLoginId(loginId);
            return session.get("permissions", new ArrayList<>());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<String> getRoleList(Object loginId, String loginType) {
        try {
            SaSession session = StpUtil.getSessionByLoginId(loginId);
            return session.get("roles", new ArrayList<>());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
