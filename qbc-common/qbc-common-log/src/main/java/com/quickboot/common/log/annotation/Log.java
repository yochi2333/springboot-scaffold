package com.quickboot.common.log.annotation;

import com.quickboot.common.core.enums.OperationType;

import java.lang.annotation.*;

/**
 * 操作日志注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    /** 操作描述 */
    String value() default "";

    /** 操作类型 */
    OperationType type() default OperationType.OTHER;
}
