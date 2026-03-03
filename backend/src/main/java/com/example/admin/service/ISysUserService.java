package com.example.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.admin.entity.SysUser;

public interface ISysUserService extends IService<SysUser> {
    SysUser getUserByUsername(String username);
}
