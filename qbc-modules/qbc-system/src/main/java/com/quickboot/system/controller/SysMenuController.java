package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysMenuCreateDTO;
import com.quickboot.system.dto.SysMenuQueryDTO;
import com.quickboot.system.dto.SysMenuUpdateDTO;
import com.quickboot.system.service.SysMenuService;
import com.quickboot.system.vo.MenuTreeVO;
import com.quickboot.system.vo.SysMenuVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单管理控制器
 */
@RestController
@RequestMapping("/sys/menu")
@Tag(name = "菜单管理")
public class SysMenuController {

    @Resource
    private SysMenuService menuService;

    @PostMapping
    @Operation(summary = "创建菜单")
    @SaCheckPermission("sys:menu:create")
    @Log(value = "创建菜单", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysMenuCreateDTO dto) {
        return R.ok(menuService.createMenu(dto));
    }

    @PutMapping
    @Operation(summary = "更新菜单")
    @SaCheckPermission("sys:menu:update")
    @Log(value = "更新菜单", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysMenuUpdateDTO dto) {
        menuService.updateMenu(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除菜单")
    @SaCheckPermission("sys:menu:delete")
    @Log(value = "删除菜单", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        menuService.deleteMenu(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询菜单详情")
    @SaCheckPermission("sys:menu:query")
    public R<SysMenuVO> detail(@PathVariable Long id) {
        return R.ok(menuService.getMenuById(id));
    }

    @GetMapping("/list")
    @Operation(summary = "查询菜单列表")
    @SaCheckPermission("sys:menu:query")
    public R<List<SysMenuVO>> list(@Valid SysMenuQueryDTO dto) {
        return R.ok(menuService.listMenus(dto));
    }

    @GetMapping("/tree")
    @Operation(summary = "获取菜单树")
    @SaCheckPermission("sys:menu:query")
    public R<List<SysMenuVO>> tree() {
        return R.ok(menuService.getMenuTree());
    }

    @GetMapping("/selectTree")
    @Operation(summary = "获取菜单选择树")
    public R<List<MenuTreeVO>> selectTree() {
        return R.ok(menuService.getMenuSelectTree());
    }
}
