package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.RoleMenuDTO;
import com.quickboot.system.dto.SysRoleCreateDTO;
import com.quickboot.system.dto.SysRoleQueryDTO;
import com.quickboot.system.dto.SysRoleUpdateDTO;
import com.quickboot.system.service.SysRoleService;
import com.quickboot.system.vo.SysRoleVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 角色管理控制器
 */
@RestController
@RequestMapping("/sys/role")
@Tag(name = "角色管理")
public class SysRoleController {

    @Resource
    private SysRoleService roleService;

    @PostMapping
    @Operation(summary = "创建角色")
    @SaCheckPermission("sys:role:create")
    @Log(value = "创建角色", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysRoleCreateDTO dto) {
        return R.ok(roleService.createRole(dto));
    }

    @PutMapping
    @Operation(summary = "更新角色")
    @SaCheckPermission("sys:role:update")
    @Log(value = "更新角色", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysRoleUpdateDTO dto) {
        roleService.updateRole(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除角色")
    @SaCheckPermission("sys:role:delete")
    @Log(value = "删除角色", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        roleService.deleteRole(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询角色详情")
    @SaCheckPermission("sys:role:query")
    public R<SysRoleVO> detail(@PathVariable Long id) {
        return R.ok(roleService.getRoleById(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询角色")
    @SaCheckPermission("sys:role:query")
    public R<PageResult<SysRoleVO>> page(@Valid SysRoleQueryDTO dto) {
        return R.ok(roleService.pageRoles(dto));
    }

    @PutMapping("/menu")
    @Operation(summary = "分配角色菜单")
    @SaCheckPermission("sys:role:grant")
    @Log(value = "分配角色菜单", type = OperationType.GRANT)
    public R<Void> assignMenus(@RequestBody @Valid RoleMenuDTO dto) {
        roleService.assignMenus(dto);
        return R.ok();
    }
}
