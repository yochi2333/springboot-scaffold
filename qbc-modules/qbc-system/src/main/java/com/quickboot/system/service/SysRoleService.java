package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.RoleMenuDTO;
import com.quickboot.system.dto.SysRoleCreateDTO;
import com.quickboot.system.dto.SysRoleQueryDTO;
import com.quickboot.system.dto.SysRoleUpdateDTO;
import com.quickboot.system.entity.SysRole;
import com.quickboot.system.vo.SysRoleVO;

/**
 * 角色服务接口
 */
public interface SysRoleService extends IService<SysRole> {

    /** 创建角色 */
    Long createRole(SysRoleCreateDTO dto);

    /** 更新角色 */
    void updateRole(SysRoleUpdateDTO dto);

    /** 删除角色 */
    void deleteRole(Long id);

    /** 查询角色详情 */
    SysRoleVO getRoleById(Long id);

    /** 分页查询角色 */
    PageResult<SysRoleVO> pageRoles(SysRoleQueryDTO dto);

    /** 分配角色菜单 */
    void assignMenus(RoleMenuDTO dto);
}
