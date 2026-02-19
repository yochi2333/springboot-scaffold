package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysUserCreateDTO;
import com.quickboot.system.dto.SysUserQueryDTO;
import com.quickboot.system.dto.SysUserUpdateDTO;
import com.quickboot.system.service.SysUserService;
import com.quickboot.system.vo.SysUserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 */
@RestController
@RequestMapping("/sys/user")
@Tag(name = "用户管理")
public class SysUserController {

    @Resource
    private SysUserService userService;

    @PostMapping
    @Operation(summary = "创建用户")
    @SaCheckPermission("sys:user:create")
    @Log(value = "创建用户", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysUserCreateDTO dto) {
        return R.ok(userService.createUser(dto));
    }

    @PutMapping
    @Operation(summary = "更新用户")
    @SaCheckPermission("sys:user:update")
    @Log(value = "更新用户", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysUserUpdateDTO dto) {
        userService.updateUser(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户")
    @SaCheckPermission("sys:user:delete")
    @Log(value = "删除用户", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询用户详情")
    @SaCheckPermission("sys:user:query")
    public R<SysUserVO> detail(@PathVariable Long id) {
        return R.ok(userService.getUserById(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询用户")
    @SaCheckPermission("sys:user:query")
    public R<PageResult<SysUserVO>> page(@Valid SysUserQueryDTO dto) {
        return R.ok(userService.pageUsers(dto));
    }
}
