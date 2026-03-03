package com.example.admin.controller;

import com.example.admin.common.JwtUtil;
import com.example.admin.common.Result;
import com.example.admin.entity.SysMenu;
import com.example.admin.entity.SysUser;
import com.example.admin.service.ISysMenuService;
import com.example.admin.service.ISysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证管理")
public class AuthController {

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private ISysMenuService sysMenuService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        SysUser user = sysUserService.getUserByUsername(request.getUsername());

        if (user == null) {
            return Result.error("用户名或密码错误");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        if (user.getStatus() == 0) {
            return Result.error("账号已被禁用");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getId());

        List<SysMenu> menus = sysMenuService.getMenusByUserId(user.getId());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        data.put("menus", menus);

        return Result.success(data);
    }

    @GetMapping("/info")
    @Operation(summary = "获取用户信息")
    public Result<Map<String, Object>> getUserInfo(@RequestAttribute("principal") SysUser user) {
        List<SysMenu> menus = sysMenuService.getMenusByUserId(user.getId());

        Map<String, Object> data = new HashMap<>();
        data.put("user", user);
        data.put("menus", menus);

        return Result.success(data);
    }

    @PostMapping("/logout")
    @Operation(summary = "用户登出")
    public Result<Void> logout() {
        return Result.success();
    }

    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }
}
