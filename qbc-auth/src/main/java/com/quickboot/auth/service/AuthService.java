package com.quickboot.auth.service;

import com.quickboot.auth.dto.LoginDTO;
import com.quickboot.auth.vo.LoginVO;

/**
 * 认证服务接口
 */
public interface AuthService {

    /** 登录 */
    LoginVO login(LoginDTO dto);

    /** 注销 */
    void logout();
}
