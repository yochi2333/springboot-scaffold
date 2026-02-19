package com.quickboot.common.core.constant;

/**
 * 微服务安全相关常量
 */
public class SecurityConstants {

    private SecurityConstants() {
    }

    /** 请求头中的用户ID */
    public static final String HEADER_USER_ID = "X-User-Id";

    /** 请求头中的用户名 */
    public static final String HEADER_USERNAME = "X-Username";

    /** 请求来源标识 (表示来自网关) */
    public static final String HEADER_FROM_GATEWAY = "X-From-Gateway";

    /** 来自网关的标记值 */
    public static final String GATEWAY_MARK = "qbc-gateway";
}
