package com.quickboot.common.core.annotation;

import java.lang.annotation.*;

/**
 * 接口限流注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RateLimit {

    /** 限流时间窗口(秒) */
    int time() default 5;

    /** 时间窗口内最大请求次数 */
    int count() default 1;

    /** 限流提示信息 */
    String message() default "请求过于频繁，请稍后再试";
}
