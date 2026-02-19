package com.quickboot.gen.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.core.domain.R;
import com.quickboot.gen.service.GenService;
import com.quickboot.gen.vo.GenPreviewVO;
import com.quickboot.gen.vo.TableInfoVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

/**
 * 代码生成控制器
 */
@RestController
@RequestMapping("/tool/gen")
@Tag(name = "代码生成")
public class GenController {

    @Resource
    private GenService genService;

    @GetMapping("/tables")
    @Operation(summary = "查询数据库表列表")
    @SaCheckPermission("tool:gen:query")
    public R<List<TableInfoVO>> tables(@RequestParam(required = false) String tableName) {
        return R.ok(genService.listTables(tableName));
    }

    @GetMapping("/preview/{tableName}")
    @Operation(summary = "预览生成代码")
    @SaCheckPermission("tool:gen:query")
    public R<List<GenPreviewVO>> preview(@PathVariable String tableName) {
        return R.ok(genService.previewCode(tableName));
    }

    @GetMapping("/download/{tableName}")
    @Operation(summary = "下载生成代码")
    @SaCheckPermission("tool:gen:download")
    public void download(@PathVariable String tableName, HttpServletResponse response) throws IOException {
        byte[] data = genService.downloadCode(tableName);
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=" + tableName + ".zip");
        response.getOutputStream().write(data);
        response.getOutputStream().flush();
    }
}
