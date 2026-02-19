# Quick Boot Cloud

基于 Spring Cloud Alibaba 的微服务快速开发脚手架，参考若依微服务版架构设计。开箱即用，支持一键改名，快速搭建自己的微服务项目。

## 技术栈

| 组件 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.2.7 | 基础框架 |
| Spring Cloud | 2023.0.3 | 微服务框架 |
| Spring Cloud Alibaba | 2023.0.3.2 | Nacos 服务注册与配置中心 |
| Spring Cloud Gateway | - | API 网关 |
| OpenFeign | - | 服务间调用 |
| SA-Token | 1.44.0 | 认证鉴权 (支持分布式 Session) |
| MyBatis-Plus | 3.5.14 | ORM 框架 |
| MapStruct | 1.6.3 | 对象映射 |
| MinIO | 8.5.14 | 对象存储 |
| SpringDoc OpenAPI | 2.6.0 | API 文档 |
| Hutool | 5.8.36 | 工具库 |

## 项目结构

```
quick-boot-cloud/
├── qbc-gateway                  网关服务           [8080]
├── qbc-auth                     认证中心           [9200]
├── qbc-api                      Feign 接口定义
│   └── qbc-api-system           系统服务 API
├── qbc-common                   公共模块
│   ├── qbc-common-core          核心通用 (R, PageQuery, 异常, 常量)
│   ├── qbc-common-redis         Redis 配置与工具
│   ├── qbc-common-mybatis       MyBatis-Plus 配置
│   ├── qbc-common-swagger       API 文档配置
│   ├── qbc-common-security      SA-Token 安全认证
│   └── qbc-common-log           操作日志 (@Log 注解)
├── qbc-modules                  业务模块
│   ├── qbc-system               系统管理           [9201]
│   ├── qbc-gen                  代码生成           [9202]
│   ├── qbc-monitor              系统监控           [9203]
│   └── qbc-file                 文件服务           [9204]
├── sql/                         数据库脚本
├── doc/                         Nacos 配置模板
└── rename.sh                    一键改名脚本
```

## 快速开始

### 1. 环境准备

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis
- Nacos 2.x
- MinIO (可选，文件服务使用 MinIO 存储时需要)

### 2. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

### 3. 配置 Nacos

在 Nacos 控制台创建共享配置：

- DataId: `application-common.yml`
- Group: `DEFAULT_GROUP`
- 内容: 复制 `doc/nacos-config/application-common.yml` 的内容，按实际环境修改数据库和 Redis 连接信息

### 4. 启动服务

按以下顺序启动：

```
1. Nacos Server         (8848)
2. qbc-gateway          (8080)
3. qbc-system           (9201)
4. qbc-auth             (9200)
5. qbc-gen              (9202)  [可选]
6. qbc-monitor          (9203)  [可选]
7. qbc-file             (9204)  [可选]
```

### 5. 验证

```bash
# 登录获取 Token
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# 携带 Token 访问接口
curl http://localhost:8080/sys/user/page \
  -H "satoken: <返回的token值>"
```

Swagger 文档：各服务直连访问 `/swagger-ui.html`

## 认证流程

```
客户端                Gateway              Auth               System
  │                     │                   │                   │
  │── POST /auth/login ─>│                   │                   │
  │                     │── 转发 ──────────>│                   │
  │                     │                   │── Feign 查询用户 ─>│
  │                     │                   │<── 返回用户信息 ──│
  │                     │                   │                   │
  │                     │                   │  校验密码
  │                     │                   │  SA-Token 登录
  │                     │                   │  权限写入 Session(Redis)
  │                     │                   │                   │
  │<── 返回 Token ──────│<── 返回 Token ────│                   │
  │                     │                   │                   │
  │── 携带 satoken 头 ──>│                   │                   │
  │                     │  校验 Token        │                   │
  │                     │  注入用户头信息     │                   │
  │                     │── 转发到目标服务 ──────────────────────>│
  │                     │                   │                   │  @SaCheckPermission
  │                     │                   │                   │  从 Redis Session 读取权限
  │<── 返回结果 ────────│<──────────────────────────────────────│
```

## 一键改名

项目提供了 `rename.sh` 脚本，克隆后可一键将项目重命名为自己的项目名。

### 用法

```bash
bash rename.sh <项目名> <模块前缀> <包名>
```

### 参数说明

| 参数 | 说明 | 示例 |
|------|------|------|
| 项目名 | 顶层目录名和 Maven 项目名 | `my-project` |
| 模块前缀 | 子模块名前缀 | `mp` |
| 包名 | Java 基础包名 | `com.mycompany` |

### 示例

```bash
git clone https://github.com/yourname/quick-boot-cloud.git
cd quick-boot-cloud
bash rename.sh my-project mp com.mycompany
```

执行后的效果：

```
my-project/
├── mp-gateway                → com.mycompany.gateway
├── mp-auth                   → com.mycompany.auth
├── mp-api/mp-api-system      → com.mycompany.api
├── mp-common/mp-common-*     → com.mycompany.common.*
├── mp-modules/mp-system      → com.mycompany.system
├── mp-modules/mp-gen         → com.mycompany.gen
├── mp-modules/mp-monitor     → com.mycompany.monitor
└── mp-modules/mp-file        → com.mycompany.file
```

脚本会自动处理：
- Maven groupId、artifactId
- Java 包名和目录结构
- 启动类名 (`QuickBootSystemApplication` → `MyProjectSystemApplication`)
- 数据库名 (`quickboot_db` → `mycompany_db`)
- 服务名、版本属性等所有引用

### 改名后验证

```bash
cd my-project
mvn clean compile
```

## 模块说明

### qbc-common-core

核心通用模块，提供：
- `R<T>` 统一响应封装
- `PageQuery` / `PageResult` 分页对象
- `BaseEntity` 基础实体 (id, createTime, updateTime, deleted)
- `BusinessException` 业务异常 + 全局异常处理器
- `SecurityConstants` 微服务安全常量

### qbc-common-security

基于 SA-Token 的微服务安全模块：
- `InnerAuthInterceptor` - 内部接口来源验证
- `StpInterfaceImpl` - 从 SA-Token Session 读取权限
- `FeignConfig` - Feign 请求拦截器，传递 Token 和用户信息
- `RateLimitAspect` - 接口限流
- `@SaCheckPermission` 权限注解支持

### qbc-common-log

操作日志模块：
- `@Log` 注解标记需要记录日志的接口
- `LogAspect` 切面，通过 Feign 远程保存操作日志

### qbc-api-system

Feign 接口定义，供其他服务调用 System 服务：
- `RemoteUserService` - 查询用户信息、权限、角色
- `RemoteLogService` - 保存操作日志、登录日志
- 包含 FallbackFactory 降级处理

### qbc-file

文件服务模块，支持本地存储和 MinIO 两种方式：
- `FileStorageService` - 存储策略接口
- `LocalFileStorageService` - 本地磁盘存储实现
- `MinioFileStorageService` - MinIO 对象存储实现
- 通过 `file.storage` 配置项切换存储方式 (`local` / `minio`)
- 提供文件上传、下载、删除、分页查询接口

## License

MIT
