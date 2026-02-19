package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysDictTypeCreateDTO;
import com.quickboot.system.dto.SysDictTypeQueryDTO;
import com.quickboot.system.dto.SysDictTypeUpdateDTO;
import com.quickboot.system.service.SysDictTypeService;
import com.quickboot.system.vo.SysDictTypeVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 字典类型控制器
 */
@RestController
@RequestMapping("/sys/dict/type")
@Tag(name = "字典类型")
public class SysDictTypeController {

    @Resource
    private SysDictTypeService dictTypeService;

    @PostMapping
    @Operation(summary = "创建字典类型")
    @SaCheckPermission("sys:dict:create")
    @Log(value = "创建字典类型", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysDictTypeCreateDTO dto) {
        return R.ok(dictTypeService.createDictType(dto));
    }

    @PutMapping
    @Operation(summary = "更新字典类型")
    @SaCheckPermission("sys:dict:update")
    @Log(value = "更新字典类型", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysDictTypeUpdateDTO dto) {
        dictTypeService.updateDictType(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除字典类型")
    @SaCheckPermission("sys:dict:delete")
    @Log(value = "删除字典类型", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        dictTypeService.deleteDictType(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询字典类型详情")
    @SaCheckPermission("sys:dict:query")
    public R<SysDictTypeVO> detail(@PathVariable Long id) {
        return R.ok(dictTypeService.getDictTypeById(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询字典类型")
    @SaCheckPermission("sys:dict:query")
    public R<PageResult<SysDictTypeVO>> page(@Valid SysDictTypeQueryDTO dto) {
        return R.ok(dictTypeService.pageDictTypes(dto));
    }
}
