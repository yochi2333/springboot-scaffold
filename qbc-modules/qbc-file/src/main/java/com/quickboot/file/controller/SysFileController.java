package com.quickboot.file.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.core.domain.PageQuery;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.core.domain.R;
import com.quickboot.file.entity.SysFile;
import com.quickboot.file.service.SysFileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 文件管理
 */
@Tag(name = "文件管理")
@RestController
@RequestMapping("/file")
public class SysFileController {

    @Resource
    private SysFileService fileService;

    @Operation(summary = "上传文件")
    @PostMapping("/upload")
    public R<SysFile> upload(@RequestParam("file") MultipartFile file) {
        return R.ok(fileService.upload(file));
    }

    @Operation(summary = "下载文件")
    @GetMapping("/download/{fileId}")
    public void download(@PathVariable Long fileId, HttpServletResponse response) throws IOException {
        SysFile sysFile = fileService.getById(fileId);
        if (sysFile == null) {
            response.setStatus(404);
            return;
        }
        byte[] data = fileService.download(fileId);
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=" + URLEncoder.encode(sysFile.getName(), StandardCharsets.UTF_8));
        response.setContentLength(data.length);
        response.getOutputStream().write(data);
    }

    @Operation(summary = "删除文件")
    @SaCheckPermission("file:delete")
    @DeleteMapping("/{fileId}")
    public R<Void> delete(@PathVariable Long fileId) {
        fileService.deleteFile(fileId);
        return R.ok();
    }

    @Operation(summary = "分页查询文件")
    @SaCheckPermission("file:list")
    @GetMapping("/page")
    public R<PageResult<SysFile>> page(PageQuery query) {
        return R.ok(fileService.page(query));
    }
}
