package com.quickboot.common.security.context;

import cn.dev33.satoken.stp.StpUtil;
import com.quickboot.common.core.constant.SecurityConstants;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * 安全上下文工具类
 * 从请求头或 SA-Token 中获取当前用户信息
 */
public class SecurityContextHolder {

    private SecurityContextHolder() {
    }

    /**
     * 获取当前用户ID
     */
    public static Long getUserId() {
        // 优先从 SA-Token 获取
        try {
            return StpUtil.getLoginIdAsLong();
        } catch (Exception e) {
            // 降级从请求头获取
            String userId = getHeader(SecurityConstants.HEADER_USER_ID);
            return userId != null ? Long.parseLong(userId) : null;
        }
    }

    /**
     * 获取当前用户名
     */
    public static String getUsername() {
        return getHeader(SecurityConstants.HEADER_USERNAME);
    }

    private static String getHeader(String name) {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs != null) {
            return attrs.getRequest().getHeader(name);
        }
        return null;
    }
}
