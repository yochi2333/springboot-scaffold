package com.quickboot.common.security.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import com.quickboot.common.security.interceptor.InnerAuthInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 微服务安全配置
 */
@Configuration
public class SecurityConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 1. 内部来源校验拦截器: 验证请求是否来自网关
        registry.addInterceptor(new InnerAuthInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/actuator/**");

        // 2. SA-Token 登录拦截器 (基于 Redis 共享 Session)
        registry.addInterceptor(new SaInterceptor(handle -> {
                    SaRouter.match("/**")
                            .notMatch("/inner/**")  // 内部 Feign 调用路径免登录
                            .check(r -> StpUtil.checkLogin());
                }))
                .addPathPatterns("/**");
    }
}
