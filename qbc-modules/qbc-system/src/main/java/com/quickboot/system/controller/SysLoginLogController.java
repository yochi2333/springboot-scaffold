package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysLoginLogQueryDTO;
import com.quickboot.system.service.SysLoginLogService;
import com.quickboot.system.vo.SysLoginLogVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 登录日志控制器
 */
@RestController
@RequestMapping("/monitor/loginlog")
@Tag(name = "登录日志")
public class SysLoginLogController {

    @Resource
    private SysLoginLogService loginLogService;

    @GetMapping("/page")
    @Operation(summary = "分页查询登录日志")
    @SaCheckPermission("monitor:loginlog:query")
    public R<PageResult<SysLoginLogVO>> page(@Valid SysLoginLogQueryDTO dto) {
        return R.ok(loginLogService.pageLoginLogs(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除登录日志")
    @SaCheckPermission("monitor:loginlog:delete")
    @Log(value = "删除登录日志", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        loginLogService.deleteLoginLog(id);
        return R.ok();
    }

    @DeleteMapping("/clean")
    @Operation(summary = "清空登录日志")
    @SaCheckPermission("monitor:loginlog:delete")
    @Log(value = "清空登录日志", type = OperationType.DELETE)
    public R<Void> clean() {
        loginLogService.cleanLoginLog();
        return R.ok();
    }
}
