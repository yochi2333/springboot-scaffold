package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysConfigCreateDTO;
import com.quickboot.system.dto.SysConfigQueryDTO;
import com.quickboot.system.dto.SysConfigUpdateDTO;
import com.quickboot.system.service.SysConfigService;
import com.quickboot.system.vo.SysConfigVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 参数配置控制器
 */
@RestController
@RequestMapping("/sys/config")
@Tag(name = "参数配置")
public class SysConfigController {

    @Resource
    private SysConfigService configService;

    @PostMapping
    @Operation(summary = "创建参数配置")
    @SaCheckPermission("sys:config:create")
    @Log(value = "创建参数配置", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysConfigCreateDTO dto) {
        return R.ok(configService.createConfig(dto));
    }

    @PutMapping
    @Operation(summary = "更新参数配置")
    @SaCheckPermission("sys:config:update")
    @Log(value = "更新参数配置", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysConfigUpdateDTO dto) {
        configService.updateConfig(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除参数配置")
    @SaCheckPermission("sys:config:delete")
    @Log(value = "删除参数配置", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        configService.deleteConfig(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询参数配置详情")
    @SaCheckPermission("sys:config:query")
    public R<SysConfigVO> detail(@PathVariable Long id) {
        return R.ok(configService.getConfigById(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询参数配置")
    @SaCheckPermission("sys:config:query")
    public R<PageResult<SysConfigVO>> page(@Valid SysConfigQueryDTO dto) {
        return R.ok(configService.pageConfigs(dto));
    }

    @GetMapping("/key/{configKey}")
    @Operation(summary = "根据参数键名查询参数值")
    public R<String> getByKey(@PathVariable String configKey) {
        return R.ok(configService.getConfigValueByKey(configKey));
    }
}
