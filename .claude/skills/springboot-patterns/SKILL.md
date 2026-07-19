---
name: springboot-patterns
description: Spring Boot 分层架构模式，适合设计 Controller、Service、Repository、DTO 和异常处理。
---

# Spring Boot 架构模式

## 分层约定

- Controller：处理 HTTP、校验入口和响应状态。
- Service：处理业务规则和事务边界。
- Repository：处理数据访问。
- DTO：处理请求和响应，不直接暴露领域对象。
- Exception Handler：统一错误响应。

## 本项目约定

- 保持 Java 8 兼容。
- 使用构造器注入。
- API 响应使用 `ApiResponse`。
- 不为演示需求引入过度抽象。

## 适用任务

- 新增 REST API。
- 重构 Controller/Service 边界。
- 增加统一异常处理。
- 为未来 JPA/Flyway 演进留出清晰边界。
