package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.*;
import com.quickboot.system.entity.SysUser;
import com.quickboot.system.vo.SysUserVO;

/**
 * 用户服务接口
 */
public interface SysUserService extends IService<SysUser> {

    /** 创建用户 */
    Long createUser(SysUserCreateDTO dto);

    /** 更新用户 */
    void updateUser(SysUserUpdateDTO dto);

    /** 删除用户(逻辑删除) */
    void deleteUser(Long id);

    /** 查询用户详情 */
    SysUserVO getUserById(Long id);

    /** 分页查询用户 */
    PageResult<SysUserVO> pageUsers(SysUserQueryDTO dto);
}
