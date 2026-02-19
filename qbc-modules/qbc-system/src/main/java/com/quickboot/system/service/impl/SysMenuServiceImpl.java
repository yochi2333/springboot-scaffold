package com.quickboot.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.system.convert.SysMenuConvert;
import com.quickboot.system.dto.SysMenuCreateDTO;
import com.quickboot.system.dto.SysMenuQueryDTO;
import com.quickboot.system.dto.SysMenuUpdateDTO;
import com.quickboot.system.entity.SysMenu;
import com.quickboot.system.mapper.SysMenuMapper;
import com.quickboot.system.service.SysMenuService;
import com.quickboot.system.vo.MenuTreeVO;
import com.quickboot.system.vo.SysMenuVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 菜单服务实现
 */
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu>
        implements SysMenuService {

    private final SysMenuConvert menuConvert;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createMenu(SysMenuCreateDTO dto) {
        // 检查同级下菜单名称唯一性
        long count = lambdaQuery()
                .eq(SysMenu::getParentId, dto.getParentId())
                .eq(SysMenu::getMenuName, dto.getMenuName())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.MENU_NAME_EXISTS);
        }

        SysMenu menu = menuConvert.toEntity(dto);
        if (menu.getSort() == null) {
            menu.setSort(0);
        }
        if (menu.getStatus() == null) {
            menu.setStatus(1);
        }
        save(menu);
        return menu.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMenu(SysMenuUpdateDTO dto) {
        SysMenu menu = getById(dto.getId());
        if (menu == null) {
            throw new BusinessException(BusinessExceptionEnum.MENU_NOT_FOUND);
        }
        // 检查同级下菜单名称唯一性（排除自身）
        Long parentId = dto.getParentId() != null ? dto.getParentId() : menu.getParentId();
        long count = lambdaQuery()
                .eq(SysMenu::getParentId, parentId)
                .eq(SysMenu::getMenuName, dto.getMenuName())
                .ne(SysMenu::getId, dto.getId())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.MENU_NAME_EXISTS);
        }
        menuConvert.updateEntity(dto, menu);
        updateById(menu);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteMenu(Long id) {
        SysMenu menu = getById(id);
        if (menu == null) {
            throw new BusinessException(BusinessExceptionEnum.MENU_NOT_FOUND);
        }
        // 检查是否有子菜单
        long childCount = lambdaQuery().eq(SysMenu::getParentId, id).count();
        if (childCount > 0) {
            throw new BusinessException(BusinessExceptionEnum.MENU_HAS_CHILDREN);
        }
        removeById(id);
    }

    @Override
    public SysMenuVO getMenuById(Long id) {
        SysMenu menu = getById(id);
        if (menu == null) {
            throw new BusinessException(BusinessExceptionEnum.MENU_NOT_FOUND);
        }
        return menuConvert.toVO(menu);
    }

    @Override
    public List<SysMenuVO> listMenus(SysMenuQueryDTO dto) {
        List<SysMenu> list = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getMenuName()), SysMenu::getMenuName, dto.getMenuName())
                .eq(dto.getStatus() != null, SysMenu::getStatus, dto.getStatus())
                .orderByAsc(SysMenu::getSort)
                .list();
        return menuConvert.toVOList(list);
    }

    @Override
    public List<SysMenuVO> getMenuTree() {
        List<SysMenu> allMenus = lambdaQuery().orderByAsc(SysMenu::getSort).list();
        List<SysMenuVO> voList = menuConvert.toVOList(allMenus);
        return buildMenuTree(voList);
    }

    @Override
    public List<MenuTreeVO> getMenuSelectTree() {
        List<SysMenu> allMenus = lambdaQuery().orderByAsc(SysMenu::getSort).list();
        List<MenuTreeVO> treeVOList = menuConvert.toTreeVOList(allMenus);
        return buildSelectTree(treeVOList);
    }

    private List<SysMenuVO> buildMenuTree(List<SysMenuVO> list) {
        Map<Long, List<SysMenuVO>> parentMap = list.stream()
                .collect(Collectors.groupingBy(SysMenuVO::getParentId));
        list.forEach(vo -> vo.setChildren(parentMap.getOrDefault(vo.getId(), new ArrayList<>())));
        return list.stream()
                .filter(vo -> vo.getParentId() == 0L)
                .collect(Collectors.toList());
    }

    private List<MenuTreeVO> buildSelectTree(List<MenuTreeVO> list) {
        Map<Long, List<MenuTreeVO>> parentMap = list.stream()
                .collect(Collectors.groupingBy(MenuTreeVO::getParentId));
        list.forEach(vo -> vo.setChildren(parentMap.getOrDefault(vo.getId(), new ArrayList<>())));
        return list.stream()
                .filter(vo -> vo.getParentId() == 0L)
                .collect(Collectors.toList());
    }
}
