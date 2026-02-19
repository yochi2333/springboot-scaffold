package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysDeptCreateDTO;
import com.quickboot.system.dto.SysDeptQueryDTO;
import com.quickboot.system.dto.SysDeptUpdateDTO;
import com.quickboot.system.service.SysDeptService;
import com.quickboot.system.vo.SysDeptVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理控制器
 */
@RestController
@RequestMapping("/sys/dept")
@Tag(name = "部门管理")
public class SysDeptController {

    @Resource
    private SysDeptService deptService;

    @PostMapping
    @Operation(summary = "创建部门")
    @SaCheckPermission("sys:dept:create")
    @Log(value = "创建部门", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysDeptCreateDTO dto) {
        return R.ok(deptService.createDept(dto));
    }

    @PutMapping
    @Operation(summary = "更新部门")
    @SaCheckPermission("sys:dept:update")
    @Log(value = "更新部门", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysDeptUpdateDTO dto) {
        deptService.updateDept(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除部门")
    @SaCheckPermission("sys:dept:delete")
    @Log(value = "删除部门", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        deptService.deleteDept(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询部门详情")
    @SaCheckPermission("sys:dept:query")
    public R<SysDeptVO> detail(@PathVariable Long id) {
        return R.ok(deptService.getDeptById(id));
    }

    @GetMapping("/list")
    @Operation(summary = "查询部门列表")
    @SaCheckPermission("sys:dept:query")
    public R<List<SysDeptVO>> list(@Valid SysDeptQueryDTO dto) {
        return R.ok(deptService.listDepts(dto));
    }

    @GetMapping("/tree")
    @Operation(summary = "获取部门树")
    @SaCheckPermission("sys:dept:query")
    public R<List<SysDeptVO>> tree() {
        return R.ok(deptService.getDeptTree());
    }
}
