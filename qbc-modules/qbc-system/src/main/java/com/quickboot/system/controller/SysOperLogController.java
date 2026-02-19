package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysOperLogQueryDTO;
import com.quickboot.system.service.SysOperLogService;
import com.quickboot.system.vo.SysOperLogVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 操作日志控制器
 */
@RestController
@RequestMapping("/monitor/operlog")
@Tag(name = "操作日志")
public class SysOperLogController {

    @Resource
    private SysOperLogService operLogService;

    @GetMapping("/page")
    @Operation(summary = "分页查询操作日志")
    @SaCheckPermission("monitor:operlog:query")
    public R<PageResult<SysOperLogVO>> page(@Valid SysOperLogQueryDTO dto) {
        return R.ok(operLogService.pageOperLogs(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除操作日志")
    @SaCheckPermission("monitor:operlog:delete")
    @Log(value = "删除操作日志", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        operLogService.deleteOperLog(id);
        return R.ok();
    }

    @DeleteMapping("/clean")
    @Operation(summary = "清空操作日志")
    @SaCheckPermission("monitor:operlog:delete")
    @Log(value = "清空操作日志", type = OperationType.DELETE)
    public R<Void> clean() {
        operLogService.cleanOperLog();
        return R.ok();
    }
}
