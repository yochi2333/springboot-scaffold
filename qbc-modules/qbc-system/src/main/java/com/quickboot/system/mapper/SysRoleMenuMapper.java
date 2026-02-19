package com.quickboot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.quickboot.system.entity.SysRoleMenu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色菜单关联 Mapper
 */
public interface SysRoleMenuMapper extends BaseMapper<SysRoleMenu> {

    /**
     * 批量插入角色菜单关联
     */
    void batchInsert(@Param("roleId") Long roleId, @Param("menuIds") List<Long> menuIds);

    /**
     * 根据角色ID删除关联
     */
    void deleteByRoleId(@Param("roleId") Long roleId);
}
