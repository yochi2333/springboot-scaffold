package com.quickboot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.quickboot.system.entity.SysUserRole;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户角色关联 Mapper
 */
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    /**
     * 批量插入用户角色关联
     */
    void batchInsert(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);

    /**
     * 根据用户ID删除关联
     */
    void deleteByUserId(@Param("userId") Long userId);
}
