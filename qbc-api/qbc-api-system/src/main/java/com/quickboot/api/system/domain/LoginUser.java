package com.quickboot.api.system.domain;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 登录用户信息（跨服务传输）
 */
@Data
public class LoginUser implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long userId;
    private String username;
    private String password;
    private String nickname;
    private Integer status;
    private Long deptId;
    private List<String> permissions;
    private List<String> roles;
}
