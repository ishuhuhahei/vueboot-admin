package com.example.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.admin.common.Result;
import com.example.admin.entity.SysMenu;
import com.example.admin.service.ISysMenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menus")
@Tag(name = "菜单管理")
public class MenuController {

    @Autowired
    private ISysMenuService sysMenuService;

    @GetMapping
    @Operation(summary = "获取菜单列表")
    public Result<List<SysMenu>> list() {
        return Result.success(sysMenuService.getAllMenus());
    }

    @GetMapping("/tree")
    @Operation(summary = "获取菜单树")
    public Result<List<SysMenu>> tree() {
        List<SysMenu> allMenus = sysMenuService.getAllMenus();
        return Result.success(buildTree(allMenus));
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取菜单详情")
    public Result<SysMenu> getById(@PathVariable Long id) {
        return Result.success(sysMenuService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建菜单")
    public Result<Void> create(@RequestBody SysMenu menu) {
        menu.setCreateTime(LocalDateTime.now());
        menu.setUpdateTime(LocalDateTime.now());
        sysMenuService.save(menu);
        return Result.success();
    }

    @PutMapping
    @Operation(summary = "更新菜单")
    public Result<Void> update(@RequestBody SysMenu menu) {
        menu.setUpdateTime(LocalDateTime.now());
        sysMenuService.updateById(menu);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除菜单")
    public Result<Void> delete(@PathVariable Long id) {
        // 检查是否有子菜单
        long count = sysMenuService.count(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getParentId, id));
        if (count > 0) {
            return Result.error("请先删除子菜单");
        }
        sysMenuService.removeById(id);
        return Result.success();
    }

    private List<SysMenu> buildTree(List<SysMenu> menus) {
        List<SysMenu> roots = menus.stream()
                .filter(menu -> menu.getParentId() == 0)
                .collect(Collectors.toList());

        for (SysMenu root : roots) {
            root.setChildren(getChildren(root.getId(), menus));
        }

        return roots;
    }

    private List<SysMenu> getChildren(Long parentId, List<SysMenu> allMenus) {
        List<SysMenu> children = allMenus.stream()
                .filter(menu -> menu.getParentId().equals(parentId))
                .collect(Collectors.toList());

        for (SysMenu child : children) {
            child.setChildren(getChildren(child.getId(), allMenus));
        }

        return children.isEmpty() ? null : children;
    }
}
