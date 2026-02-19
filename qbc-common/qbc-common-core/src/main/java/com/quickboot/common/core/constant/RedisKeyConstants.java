package com.quickboot.common.core.constant;

/**
 * Redis Key 常量
 */
public class RedisKeyConstants {

    private RedisKeyConstants() {
    }

    /** 接口限流 Key 前缀 */
    public static final String RATE_LIMIT_PREFIX = "rate_limit:";

    /** 字典缓存 Key 前缀 */
    public static final String DICT_PREFIX = "sys:dict:";

    /** 参数配置缓存 Key 前缀 */
    public static final String CONFIG_PREFIX = "sys:config:";
}
