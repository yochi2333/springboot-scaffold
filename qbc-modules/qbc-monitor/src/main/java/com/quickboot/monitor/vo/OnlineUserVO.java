package com.quickboot.monitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 在线用户信息
 */
@Data
@Schema(description = "在线用户信息")
public class OnlineUserVO {

    @Schema(description = "会话Token")
    private String token;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "登录IP")
    private String ip;

    @Schema(description = "登录时间")
    private String loginTime;
}
