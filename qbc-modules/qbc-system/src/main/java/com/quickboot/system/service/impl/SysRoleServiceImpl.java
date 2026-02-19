package com.quickboot.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.convert.SysRoleConvert;
import com.quickboot.system.dto.RoleMenuDTO;
import com.quickboot.system.dto.SysRoleCreateDTO;
import com.quickboot.system.dto.SysRoleQueryDTO;
import com.quickboot.system.dto.SysRoleUpdateDTO;
import com.quickboot.system.entity.SysRole;
import com.quickboot.system.entity.SysUserRole;
import com.quickboot.system.mapper.SysRoleMapper;
import com.quickboot.system.mapper.SysRoleMenuMapper;
import com.quickboot.system.mapper.SysUserRoleMapper;
import com.quickboot.system.service.SysRoleService;
import com.quickboot.system.vo.SysRoleVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色服务实现
 */
@Service
@RequiredArgsConstructor
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole>
        implements SysRoleService {

    private final SysRoleConvert roleConvert;
    private final SysRoleMenuMapper roleMenuMapper;
    private final SysUserRoleMapper userRoleMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createRole(SysRoleCreateDTO dto) {
        // 检查角色名称唯一性
        long nameCount = lambdaQuery().eq(SysRole::getRoleName, dto.getRoleName()).count();
        if (nameCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_NAME_EXISTS);
        }
        // 检查角色权限字符唯一性
        long keyCount = lambdaQuery().eq(SysRole::getRoleKey, dto.getRoleKey()).count();
        if (keyCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_KEY_EXISTS);
        }

        SysRole role = roleConvert.toEntity(dto);
        if (role.getSort() == null) {
            role.setSort(0);
        }
        if (role.getStatus() == null) {
            role.setStatus(1);
        }
        save(role);
        return role.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRole(SysRoleUpdateDTO dto) {
        SysRole role = getById(dto.getId());
        if (role == null) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_NOT_FOUND);
        }
        // 检查角色名称唯一性（排除自身）
        long nameCount = lambdaQuery()
                .eq(SysRole::getRoleName, dto.getRoleName())
                .ne(SysRole::getId, dto.getId())
                .count();
        if (nameCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_NAME_EXISTS);
        }
        // 检查角色权限字符唯一性（排除自身）
        long keyCount = lambdaQuery()
                .eq(SysRole::getRoleKey, dto.getRoleKey())
                .ne(SysRole::getId, dto.getId())
                .count();
        if (keyCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_KEY_EXISTS);
        }
        roleConvert.updateEntity(dto, role);
        updateById(role);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRole(Long id) {
        SysRole role = getById(id);
        if (role == null) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_NOT_FOUND);
        }
        // 检查角色是否已分配用户
        long userCount = userRoleMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getRoleId, id));
        if (userCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_HAS_USERS);
        }
        // 删除角色菜单关联
        roleMenuMapper.deleteByRoleId(id);
        removeById(id);
    }

    @Override
    public SysRoleVO getRoleById(Long id) {
        SysRole role = getById(id);
        if (role == null) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_NOT_FOUND);
        }
        return roleConvert.toVO(role);
    }

    @Override
    public PageResult<SysRoleVO> pageRoles(SysRoleQueryDTO dto) {
        Page<SysRole> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getRoleName()), SysRole::getRoleName, dto.getRoleName())
                .like(StrUtil.isNotBlank(dto.getRoleKey()), SysRole::getRoleKey, dto.getRoleKey())
                .eq(dto.getStatus() != null, SysRole::getStatus, dto.getStatus())
                .orderByAsc(SysRole::getSort)
                .page(PageUtils.toPage(dto));
        List<SysRoleVO> voList = roleConvert.toVOList(page.getRecords());
        return new PageResult<>(page.getTotal(), voList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignMenus(RoleMenuDTO dto) {
        SysRole role = getById(dto.getRoleId());
        if (role == null) {
            throw new BusinessException(BusinessExceptionEnum.ROLE_NOT_FOUND);
        }
        // 先删除原有关联
        roleMenuMapper.deleteByRoleId(dto.getRoleId());
        // 批量插入新关联
        if (dto.getMenuIds() != null && !dto.getMenuIds().isEmpty()) {
            roleMenuMapper.batchInsert(dto.getRoleId(), dto.getMenuIds());
        }
    }
}
