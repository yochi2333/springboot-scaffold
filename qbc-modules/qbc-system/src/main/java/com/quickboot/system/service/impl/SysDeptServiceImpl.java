package com.quickboot.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.system.convert.SysDeptConvert;
import com.quickboot.system.dto.SysDeptCreateDTO;
import com.quickboot.system.dto.SysDeptQueryDTO;
import com.quickboot.system.dto.SysDeptUpdateDTO;
import com.quickboot.system.entity.SysDept;
import com.quickboot.system.entity.SysUser;
import com.quickboot.system.mapper.SysDeptMapper;
import com.quickboot.system.mapper.SysUserMapper;
import com.quickboot.system.service.SysDeptService;
import com.quickboot.system.vo.SysDeptVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 部门服务实现
 */
@Service
@RequiredArgsConstructor
public class SysDeptServiceImpl extends ServiceImpl<SysDeptMapper, SysDept>
        implements SysDeptService {

    private final SysDeptConvert deptConvert;
    private final SysUserMapper userMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDept(SysDeptCreateDTO dto) {
        // 检查同级下部门名称唯一性
        long count = lambdaQuery()
                .eq(SysDept::getParentId, dto.getParentId())
                .eq(SysDept::getDeptName, dto.getDeptName())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_NAME_EXISTS);
        }

        SysDept dept = deptConvert.toEntity(dto);
        // 设置祖级路径
        if (dto.getParentId() == 0L) {
            dept.setAncestors("0");
        } else {
            SysDept parent = getById(dto.getParentId());
            if (parent == null) {
                throw new BusinessException(BusinessExceptionEnum.DEPT_NOT_FOUND);
            }
            dept.setAncestors(parent.getAncestors() + "," + parent.getId());
        }
        if (dept.getSort() == null) {
            dept.setSort(0);
        }
        if (dept.getStatus() == null) {
            dept.setStatus(1);
        }
        save(dept);
        return dept.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDept(SysDeptUpdateDTO dto) {
        SysDept dept = getById(dto.getId());
        if (dept == null) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_NOT_FOUND);
        }
        // 检查同级下部门名称唯一性（排除自身）
        long count = lambdaQuery()
                .eq(SysDept::getParentId, dto.getParentId() != null ? dto.getParentId() : dept.getParentId())
                .eq(SysDept::getDeptName, dto.getDeptName())
                .ne(SysDept::getId, dto.getId())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_NAME_EXISTS);
        }
        deptConvert.updateEntity(dto, dept);
        // 更新祖级路径
        if (dto.getParentId() != null) {
            if (dto.getParentId() == 0L) {
                dept.setAncestors("0");
            } else {
                SysDept parent = getById(dto.getParentId());
                if (parent == null) {
                    throw new BusinessException(BusinessExceptionEnum.DEPT_NOT_FOUND);
                }
                dept.setAncestors(parent.getAncestors() + "," + parent.getId());
            }
        }
        updateById(dept);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDept(Long id) {
        SysDept dept = getById(id);
        if (dept == null) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_NOT_FOUND);
        }
        // 检查是否有子部门
        long childCount = lambdaQuery().eq(SysDept::getParentId, id).count();
        if (childCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_HAS_CHILDREN);
        }
        // 检查部门下是否有用户
        long userCount = userMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysUser>()
                        .eq(SysUser::getDeptId, id));
        if (userCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_HAS_USERS);
        }
        removeById(id);
    }

    @Override
    public SysDeptVO getDeptById(Long id) {
        SysDept dept = getById(id);
        if (dept == null) {
            throw new BusinessException(BusinessExceptionEnum.DEPT_NOT_FOUND);
        }
        return deptConvert.toVO(dept);
    }

    @Override
    public List<SysDeptVO> listDepts(SysDeptQueryDTO dto) {
        List<SysDept> list = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getDeptName()), SysDept::getDeptName, dto.getDeptName())
                .eq(dto.getStatus() != null, SysDept::getStatus, dto.getStatus())
                .orderByAsc(SysDept::getSort)
                .list();
        return deptConvert.toVOList(list);
    }

    @Override
    public List<SysDeptVO> getDeptTree() {
        List<SysDept> allDepts = lambdaQuery().orderByAsc(SysDept::getSort).list();
        List<SysDeptVO> voList = deptConvert.toVOList(allDepts);
        return buildTree(voList);
    }

    /**
     * 构建部门树
     */
    private List<SysDeptVO> buildTree(List<SysDeptVO> list) {
        Map<Long, List<SysDeptVO>> parentMap = list.stream()
                .collect(Collectors.groupingBy(SysDeptVO::getParentId));
        list.forEach(vo -> vo.setChildren(parentMap.getOrDefault(vo.getId(), new ArrayList<>())));
        return list.stream()
                .filter(vo -> vo.getParentId() == 0L)
                .collect(Collectors.toList());
    }
}
