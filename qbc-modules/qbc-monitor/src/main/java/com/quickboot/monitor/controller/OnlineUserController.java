package com.quickboot.monitor.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
import com.quickboot.common.core.domain.R;
import com.quickboot.common.log.annotation.Log;
import com.quickboot.common.core.enums.OperationType;
import com.quickboot.monitor.vo.OnlineUserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 在线用户控制器
 */
@RestController
@RequestMapping("/monitor/online")
@Tag(name = "在线用户")
public class OnlineUserController {

    @GetMapping("/list")
    @Operation(summary = "获取在线用户列表")
    @SaCheckPermission("monitor:online:query")
    public R<List<OnlineUserVO>> list() {
        List<OnlineUserVO> onlineUsers = new ArrayList<>();
        // 获取所有活跃 token
        List<String> tokenValues = StpUtil.searchTokenValue("", 0, -1, true);
        for (String token : tokenValues) {
            // 去掉前缀获取纯token值
            String tokenValue = token.replace(StpUtil.getStpLogic().getConfigOrGlobal().getTokenName() + ":", "");
            try {
                Object loginId = StpUtil.getLoginIdByToken(tokenValue);
                if (loginId == null) {
                    continue;
                }
                Long userId = Long.parseLong(loginId.toString());
                OnlineUserVO vo = new OnlineUserVO();
                vo.setToken(tokenValue);
                vo.setUserId(userId);
                // TODO 微服务架构下无法直接查询数据库，需通过 RemoteUserService 获取用户名
                onlineUsers.add(vo);
            } catch (Exception ignored) {
            }
        }
        return R.ok(onlineUsers);
    }

    @DeleteMapping("/{token}")
    @Operation(summary = "强退用户")
    @SaCheckPermission("monitor:online:forceLogout")
    @Log(value = "强退用户", type = OperationType.OTHER)
    public R<Void> forceLogout(@PathVariable String token) {
        StpUtil.kickoutByTokenValue(token);
        return R.ok();
    }
}
