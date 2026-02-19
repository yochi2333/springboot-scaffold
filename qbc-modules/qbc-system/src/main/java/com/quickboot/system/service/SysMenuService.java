package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.system.dto.SysMenuCreateDTO;
import com.quickboot.system.dto.SysMenuQueryDTO;
import com.quickboot.system.dto.SysMenuUpdateDTO;
import com.quickboot.system.entity.SysMenu;
import com.quickboot.system.vo.MenuTreeVO;
import com.quickboot.system.vo.SysMenuVO;

import java.util.List;

/**
 * 菜单服务接口
 */
public interface SysMenuService extends IService<SysMenu> {

    /** 创建菜单 */
    Long createMenu(SysMenuCreateDTO dto);

    /** 更新菜单 */
    void updateMenu(SysMenuUpdateDTO dto);

    /** 删除菜单 */
    void deleteMenu(Long id);

    /** 查询菜单详情 */
    SysMenuVO getMenuById(Long id);

    /** 查询菜单列表 */
    List<SysMenuVO> listMenus(SysMenuQueryDTO dto);

    /** 获取菜单树 */
    List<SysMenuVO> getMenuTree();

    /** 获取菜单选择树（精简版） */
    List<MenuTreeVO> getMenuSelectTree();
}
