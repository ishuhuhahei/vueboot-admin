---
AIGC:
    ContentProducer: Minimax Agent AI
    ContentPropagator: Minimax Agent AI
    Label: AIGC
    ProduceID: 210f41a413483466624e20a9f82599de
    PropagateID: 210f41a413483466624e20a9f82599de
    ReservedCode1: 30460221008c85175ab93c3d4420c9225a74ac37192a3d3ae8369c358a299851ce09517ae4022100828d155171d69ae11c3ceb3c6d5899061b5a9e31683bf970a86fbe062e6ba8f3
    ReservedCode2: 304402203b5165375f6bde8e8cc530c2a702fd8b12231a999e2e7bc437dffca503fe371702203668eeadfe56b86eaa5bd4e5a6b14076c5a93193f751a9b15e0ba27132bcf707
---

# VueBoot-Admin

基于 Vue 3 + Spring Boot 3 的后端管理系统

## 项目简介

VueBoot-Admin 是一个现代化的后端管理系统，采用前后端分离架构，基于 RBAC（基于角色的访问控制）模型设计。

## 技术栈

### 前端
- Vue 3 (Composition API)
- Vite (构建工具)
- Element Plus (UI 组件库)
- Pinia (状态管理)
- Vue Router (路由管理)
- Axios (HTTP 客户端)

### 后端
- Java 17
- Spring Boot 3
- Spring Security
- MyBatis Plus
- MySQL 8.0+

## 功能特性

- 用户管理：增删改查、状态管理、密码重置
- 角色管理：角色 CRUD、权限分配
- 菜单管理：树形菜单、动态路由
- JWT 认证：无状态认证
- 权限控制：基于角色的访问控制

## 快速开始

### 前置要求

- Node.js 18+
- JDK 17+
- MySQL 8.0+

### 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE vueboot_admin;
```

2. 执行初始化脚本：
```bash
mysql -u root -p vueboot_admin < database.sql
```

3. 修改后端配置（可选）：
```yaml
# backend/src/main/resources/application.yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/vueboot_admin?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false
    username: your_username
    password: your_password
```

### 启动后端

```bash
cd backend
./mvnw spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端服务将在 http://localhost:5173 启动

### 登录信息

- 用户名：admin
- 密码：123456

## 项目结构

```
vueboot-admin/
├── backend/                 # Spring Boot 后端
│   ├── src/main/java/
│   │   └── com/example/admin/
│   │       ├── config/     # 配置类
│   │       ├── controller/ # 控制器
│   │       ├── entity/     # 实体类
│   │       ├── mapper/     # 数据访问层
│   │       ├── service/    # 业务逻辑
│   │       └── common/     # 公共类
│   └── src/main/resources/
│       └── application.yml
├── frontend/               # Vue 3 前端
│   ├── src/
│   │   ├── api/          # API 接口
│   │   ├── components/   # 组件
│   │   ├── layout/      # 布局
│   │   ├── router/      # 路由
│   │   ├── store/       # 状态管理
│   │   └── views/       # 页面视图
│   └── package.json
├── database.sql           # 数据库脚本
└── README.md
```

## API 文档

启动后端后访问：http://localhost:8080/swagger-ui.html

## 许可证

MIT License
