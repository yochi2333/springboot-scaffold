package com.quickboot.common.security.config;

import cn.dev33.satoken.stp.StpUtil;
import com.quickboot.common.core.constant.SecurityConstants;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Feign 请求拦截器配置
 * 在服务间 Feign 调用时传递 Token 和用户头信息
 */
@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor requestInterceptor() {
        return template -> {
            // 传递 SA-Token
            try {
                String tokenValue = StpUtil.getTokenValue();
                if (tokenValue != null) {
                    template.header("satoken", tokenValue);
                }
            } catch (Exception ignored) {
            }
            // 传递网关标记 (Feign 内部调用也标记为来自网关，内部服务间互信)
            template.header(SecurityConstants.HEADER_FROM_GATEWAY, SecurityConstants.GATEWAY_MARK);
            // 传递用户ID
            try {
                template.header(SecurityConstants.HEADER_USER_ID,
                        String.valueOf(StpUtil.getLoginIdAsLong()));
            } catch (Exception ignored) {
            }
        };
    }
}
