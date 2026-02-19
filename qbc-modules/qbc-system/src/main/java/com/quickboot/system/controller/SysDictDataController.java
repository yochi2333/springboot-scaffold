package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysDictDataCreateDTO;
import com.quickboot.system.dto.SysDictDataQueryDTO;
import com.quickboot.system.dto.SysDictDataUpdateDTO;
import com.quickboot.system.service.SysDictDataService;
import com.quickboot.system.vo.SysDictDataVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字典数据控制器
 */
@RestController
@RequestMapping("/sys/dict/data")
@Tag(name = "字典数据")
public class SysDictDataController {

    @Resource
    private SysDictDataService dictDataService;

    @PostMapping
    @Operation(summary = "创建字典数据")
    @SaCheckPermission("sys:dict:create")
    @Log(value = "创建字典数据", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysDictDataCreateDTO dto) {
        return R.ok(dictDataService.createDictData(dto));
    }

    @PutMapping
    @Operation(summary = "更新字典数据")
    @SaCheckPermission("sys:dict:update")
    @Log(value = "更新字典数据", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysDictDataUpdateDTO dto) {
        dictDataService.updateDictData(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除字典数据")
    @SaCheckPermission("sys:dict:delete")
    @Log(value = "删除字典数据", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        dictDataService.deleteDictData(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询字典数据详情")
    @SaCheckPermission("sys:dict:query")
    public R<SysDictDataVO> detail(@PathVariable Long id) {
        return R.ok(dictDataService.getDictDataById(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询字典数据")
    @SaCheckPermission("sys:dict:query")
    public R<PageResult<SysDictDataVO>> page(@Valid SysDictDataQueryDTO dto) {
        return R.ok(dictDataService.pageDictDatas(dto));
    }

    @GetMapping("/type/{dictType}")
    @Operation(summary = "根据字典类型查询字典数据")
    public R<List<SysDictDataVO>> listByType(@PathVariable String dictType) {
        return R.ok(dictDataService.listByDictType(dictType));
    }
}
