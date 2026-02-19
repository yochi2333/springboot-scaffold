package com.quickboot.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.dto.SysNoticeCreateDTO;
import com.quickboot.system.dto.SysNoticeQueryDTO;
import com.quickboot.system.dto.SysNoticeUpdateDTO;
import com.quickboot.system.service.SysNoticeService;
import com.quickboot.system.vo.SysNoticeVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 通知公告控制器
 */
@RestController
@RequestMapping("/sys/notice")
@Tag(name = "通知公告")
public class SysNoticeController {

    @Resource
    private SysNoticeService noticeService;

    @PostMapping
    @Operation(summary = "创建通知公告")
    @SaCheckPermission("sys:notice:create")
    @Log(value = "创建通知公告", type = OperationType.CREATE)
    public R<Long> create(@RequestBody @Valid SysNoticeCreateDTO dto) {
        return R.ok(noticeService.createNotice(dto));
    }

    @PutMapping
    @Operation(summary = "更新通知公告")
    @SaCheckPermission("sys:notice:update")
    @Log(value = "更新通知公告", type = OperationType.UPDATE)
    public R<Void> update(@RequestBody @Valid SysNoticeUpdateDTO dto) {
        noticeService.updateNotice(dto);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除通知公告")
    @SaCheckPermission("sys:notice:delete")
    @Log(value = "删除通知公告", type = OperationType.DELETE)
    public R<Void> delete(@PathVariable Long id) {
        noticeService.deleteNotice(id);
        return R.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询通知公告详情")
    @SaCheckPermission("sys:notice:query")
    public R<SysNoticeVO> detail(@PathVariable Long id) {
        return R.ok(noticeService.getNoticeById(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询通知公告")
    @SaCheckPermission("sys:notice:query")
    public R<PageResult<SysNoticeVO>> page(@Valid SysNoticeQueryDTO dto) {
        return R.ok(noticeService.pageNotices(dto));
    }
}
