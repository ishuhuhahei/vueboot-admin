package com.example.admin.entity;

import lombok.Data;

import java.util.List;

@Data
public class RoleMenuDTO {
    private Long roleId;
    private List<Long> menuIds;
}
