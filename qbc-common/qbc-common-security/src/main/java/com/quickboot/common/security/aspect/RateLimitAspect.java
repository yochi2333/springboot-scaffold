package com.quickboot.common.security.aspect;

import cn.dev33.satoken.stp.StpUtil;
import com.quickboot.common.core.annotation.RateLimit;
import com.quickboot.common.core.constant.RedisKeyConstants;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.concurrent.TimeUnit;

/**
 * 接口限流切面
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class RateLimitAspect {

    private final StringRedisTemplate stringRedisTemplate;

    @Around("@annotation(rateLimit)")
    public Object around(ProceedingJoinPoint joinPoint, RateLimit rateLimit) throws Throwable {
        HttpServletRequest request = getRequest();
        String uri = request.getRequestURI();
        String clientId = getClientIdentifier();
        String key = RedisKeyConstants.RATE_LIMIT_PREFIX + uri + ":" + clientId;

        Long count = stringRedisTemplate.opsForValue().increment(key);
        if (count != null && count == 1) {
            stringRedisTemplate.expire(key, rateLimit.time(), TimeUnit.SECONDS);
        }

        if (count != null && count > rateLimit.count()) {
            log.warn("接口限流: key={}, count={}", key, count);
            throw new BusinessException(BusinessExceptionEnum.RATE_LIMIT_EXCEEDED);
        }

        return joinPoint.proceed();
    }

    private HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new BusinessException(500, "无法获取请求信息");
        }
        return attributes.getRequest();
    }

    private String getClientIdentifier() {
        try {
            return String.valueOf(StpUtil.getLoginId());
        } catch (Exception e) {
            return getRequest().getRemoteAddr();
        }
    }
}
