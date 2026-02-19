package com.quickboot.gateway.filter;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.text.AntPathMatcher;
import cn.hutool.core.util.StrUtil;
import com.quickboot.common.core.constant.SecurityConstants;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/**
 * 全局认证过滤器
 */
@Component
public class AuthFilter implements GlobalFilter, Ordered {

    private static final List<String> WHITE_LIST = Arrays.asList(
            "/auth/login",
            "/auth/register",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/doc.html",
            "/webjars/**",
            "/favicon.ico"
    );

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 1. 白名单直接放行（添加网关标记）
        if (isWhiteListed(path)) {
            ServerHttpRequest mutableRequest = request.mutate()
                    .header(SecurityConstants.HEADER_FROM_GATEWAY, SecurityConstants.GATEWAY_MARK)
                    .build();
            return chain.filter(exchange.mutate().request(mutableRequest).build());
        }

        // 2. 获取 Token
        String token = request.getHeaders().getFirst("satoken");
        if (StrUtil.isBlank(token)) {
            return unauthorizedResponse(exchange, "未提供 Token");
        }

        // 3. 校验 Token 有效性
        Object loginId;
        try {
            loginId = StpUtil.getLoginIdByToken(token);
            if (loginId == null) {
                return unauthorizedResponse(exchange, "Token 无效或已过期");
            }
        } catch (Exception e) {
            return unauthorizedResponse(exchange, "Token 校验失败");
        }

        // 4. 将用户信息注入到请求头中
        ServerHttpRequest mutableRequest = request.mutate()
                .header(SecurityConstants.HEADER_USER_ID, loginId.toString())
                .header(SecurityConstants.HEADER_FROM_GATEWAY, SecurityConstants.GATEWAY_MARK)
                .build();

        return chain.filter(exchange.mutate().request(mutableRequest).build());
    }

    @Override
    public int getOrder() {
        return -200;
    }

    private boolean isWhiteListed(String path) {
        return WHITE_LIST.stream().anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    private Mono<Void> unauthorizedResponse(ServerWebExchange exchange, String msg) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        String body = "{\"code\":401,\"msg\":\"" + msg + "\",\"data\":null}";
        DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }
}
