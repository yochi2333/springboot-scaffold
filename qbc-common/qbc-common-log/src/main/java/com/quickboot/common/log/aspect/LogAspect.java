package com.quickboot.common.log.aspect;

import com.quickboot.api.system.RemoteLogService;
import com.quickboot.api.system.domain.SysOperLogDTO;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.security.context.SecurityContextHolder;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * AOP 日志切面（微服务版：通过 Feign 远程保存日志）
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class LogAspect {

    private final RemoteLogService remoteLogService;

    @Around("@annotation(logAnno)")
    public Object around(ProceedingJoinPoint joinPoint, Log logAnno) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        String ip = "";
        String url = "";
        String method = "";
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            ip = request.getRemoteAddr();
            url = request.getRequestURI();
            method = request.getMethod();
        }

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringTypeName();
        String methodName = signature.getName();
        String params = Arrays.toString(joinPoint.getArgs());

        long startTime = System.currentTimeMillis();
        Object result = null;
        Throwable error = null;
        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable t) {
            error = t;
            throw t;
        } finally {
            long costTime = System.currentTimeMillis() - startTime;

            log.info("操作日志 | {} | {} | {}.{} | {} {} | IP:{} | 耗时:{}ms | {}",
                    logAnno.value(), logAnno.type(),
                    className, methodName, method, url, ip, costTime,
                    error == null ? "成功" : "失败:" + error.getMessage());

            // 通过 Feign 远程保存日志
            try {
                SysOperLogDTO operLog = new SysOperLogDTO();
                operLog.setTitle(logAnno.value());
                operLog.setOperType(logAnno.type().name());
                operLog.setMethod(className + "." + methodName + "()");
                operLog.setUrl(url);
                operLog.setRequestMethod(method);
                operLog.setParam(truncate(params, 2000));
                operLog.setIp(ip);
                operLog.setCostTime(costTime);
                operLog.setOperTime(LocalDateTime.now());

                if (error == null) {
                    operLog.setStatus(1);
                    operLog.setResult(truncate(result != null ? result.toString() : "", 2000));
                } else {
                    operLog.setStatus(0);
                    operLog.setErrorMsg(truncate(error.getMessage(), 2000));
                }

                operLog.setOperUserId(SecurityContextHolder.getUserId());
                remoteLogService.insertOperLog(operLog);
            } catch (Exception e) {
                log.error("远程保存操作日志异常", e);
            }
        }
    }

    private String truncate(String str, int maxLength) {
        if (str == null) {
            return "";
        }
        return str.length() > maxLength ? str.substring(0, maxLength) : str;
    }
}
