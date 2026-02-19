package com.quickboot.system.controller.inner;

import com.quickboot.api.system.domain.LoginUser;
import com.quickboot.common.core.domain.R;
import com.quickboot.system.entity.SysUser;
import com.quickboot.system.mapper.SysMenuMapper;
import com.quickboot.system.mapper.SysRoleMapper;
import com.quickboot.system.service.SysUserService;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

/**
 * 内部接口 - 用户服务 (供 qbc-auth 等服务通过 Feign 调用)
 */
@Hidden
@RestController
@RequestMapping("/inner/user")
public class InnerUserController {

    @Resource
    private SysUserService userService;
    @Resource
    private SysMenuMapper menuMapper;
    @Resource
    private SysRoleMapper roleMapper;

    @GetMapping("/info/{username}")
    public R<LoginUser> getUserInfoByUsername(@PathVariable String username) {
        SysUser user = userService.lambdaQuery()
                .eq(SysUser::getUsername, username)
                .one();
        if (user == null) {
            return R.fail("用户不存在");
        }
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getId());
        loginUser.setUsername(user.getUsername());
        loginUser.setPassword(user.getPassword());
        loginUser.setNickname(user.getNickname());
        loginUser.setStatus(user.getStatus());
        loginUser.setDeptId(user.getDeptId());

        // 查询权限和角色
        List<String> roleKeys = roleMapper.selectRoleKeysByUserId(user.getId());
        loginUser.setRoles(roleKeys);

        if (roleKeys.contains("admin")) {
            loginUser.setPermissions(Collections.singletonList("*:*:*"));
        } else {
            loginUser.setPermissions(menuMapper.selectPermissionsByUserId(user.getId()));
        }

        return R.ok(loginUser);
    }

    @GetMapping("/permissions/{userId}")
    public R<List<String>> getUserPermissions(@PathVariable Long userId) {
        List<String> roleKeys = roleMapper.selectRoleKeysByUserId(userId);
        if (roleKeys.contains("admin")) {
            return R.ok(Collections.singletonList("*:*:*"));
        }
        return R.ok(menuMapper.selectPermissionsByUserId(userId));
    }

    @GetMapping("/roles/{userId}")
    public R<List<String>> getUserRoles(@PathVariable Long userId) {
        return R.ok(roleMapper.selectRoleKeysByUserId(userId));
    }
}
