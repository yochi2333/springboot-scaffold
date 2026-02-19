package com.quickboot.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.convert.SysRoleConvert;
import com.quickboot.system.convert.SysUserConvert;
import com.quickboot.system.dto.*;
import com.quickboot.system.entity.SysDept;
import com.quickboot.system.entity.SysRole;
import com.quickboot.system.entity.SysUser;
import com.quickboot.system.mapper.SysDeptMapper;
import com.quickboot.system.mapper.SysRoleMapper;
import com.quickboot.system.mapper.SysUserMapper;
import com.quickboot.system.mapper.SysUserRoleMapper;
import com.quickboot.system.service.SysUserService;
import com.quickboot.system.vo.SysUserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    private final SysUserConvert userConvert;
    private final SysRoleConvert roleConvert;
    private final SysUserRoleMapper userRoleMapper;
    private final SysRoleMapper roleMapper;
    private final SysDeptMapper deptMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createUser(SysUserCreateDTO dto) {
        // 检查用户名唯一性
        long count = lambdaQuery()
                .eq(SysUser::getUsername, dto.getUsername())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.USERNAME_EXISTS);
        }
        // 构建实体
        SysUser user = userConvert.toEntity(dto);
        // 密码加密
        user.setPassword(BCrypt.hashpw(dto.getPassword()));
        user.setStatus(1);
        save(user);

        // 保存用户角色关联
        if (CollUtil.isNotEmpty(dto.getRoleIds())) {
            userRoleMapper.batchInsert(user.getId(), dto.getRoleIds());
        }
        return user.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUser(SysUserUpdateDTO dto) {
        SysUser user = getById(dto.getId());
        if (user == null) {
            throw new BusinessException(BusinessExceptionEnum.USER_NOT_FOUND);
        }
        userConvert.updateEntity(dto, user);
        updateById(user);

        // 更新用户角色关联
        if (dto.getRoleIds() != null) {
            userRoleMapper.deleteByUserId(dto.getId());
            if (!dto.getRoleIds().isEmpty()) {
                userRoleMapper.batchInsert(dto.getId(), dto.getRoleIds());
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Long id) {
        SysUser user = getById(id);
        if (user == null) {
            throw new BusinessException(BusinessExceptionEnum.USER_NOT_FOUND);
        }
        removeById(id);
        // 删除用户角色关联
        userRoleMapper.deleteByUserId(id);
    }

    @Override
    public SysUserVO getUserById(Long id) {
        SysUser user = getById(id);
        if (user == null) {
            throw new BusinessException(BusinessExceptionEnum.USER_NOT_FOUND);
        }
        return buildUserVO(user);
    }

    @Override
    public PageResult<SysUserVO> pageUsers(SysUserQueryDTO dto) {
        Page<SysUser> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getUsername()), SysUser::getUsername, dto.getUsername())
                .like(StrUtil.isNotBlank(dto.getNickname()), SysUser::getNickname, dto.getNickname())
                .eq(dto.getStatus() != null, SysUser::getStatus, dto.getStatus())
                .orderByDesc(SysUser::getCreateTime)
                .page(PageUtils.toPage(dto));

        List<SysUserVO> voList = page.getRecords().stream()
                .map(this::buildUserVO)
                .toList();
        return new PageResult<>(page.getTotal(), voList);
    }

    /**
     * 构建用户VO（含部门名和角色）
     */
    private SysUserVO buildUserVO(SysUser user) {
        SysUserVO vo = userConvert.toVO(user);
        // 查询部门名称
        if (user.getDeptId() != null) {
            SysDept dept = deptMapper.selectById(user.getDeptId());
            if (dept != null) {
                vo.setDeptName(dept.getDeptName());
            }
        }
        // 查询用户角色
        List<SysRole> roles = roleMapper.selectRolesByUserId(user.getId());
        vo.setRoles(roleConvert.toVOList(roles));
        return vo;
    }
}
