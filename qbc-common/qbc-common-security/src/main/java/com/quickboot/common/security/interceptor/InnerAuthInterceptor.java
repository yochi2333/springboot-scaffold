package com.quickboot.common.security.interceptor;

import com.quickboot.common.core.constant.SecurityConstants;
import com.quickboot.common.core.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 内部来源校验拦截器
 * 确保请求来自网关或内部服务，防止绕过网关直连
 */
public class InnerAuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String from = request.getHeader(SecurityConstants.HEADER_FROM_GATEWAY);
        if (!SecurityConstants.GATEWAY_MARK.equals(from)) {
            throw new BusinessException(403, "非法请求来源");
        }
        return true;
    }
}
