---
name: springboot-security
description: Spring Boot 安全开发说明，适合认证、授权、输入校验、CORS、CSRF 和错误响应审查。
---

# Spring Boot 安全

## 当前 demo 状态

本项目默认没有认证鉴权，适合演练安全审查。不要把当前状态称为生产安全。

## 检查重点

- 请求 DTO 是否使用 Bean Validation。
- 错误响应是否暴露内部异常。
- 是否硬编码密钥。
- 是否记录敏感数据。
- 如果引入登录，是否使用 Spring Security。
- 如果引入跨域，CORS 是否白名单化。
- 如果引入写操作认证，是否考虑 CSRF 或 token 方案。

## 生产演进建议

- 增加认证和授权。
- 增加统一安全配置。
- 增加限流。
- 增加审计日志和敏感数据脱敏。
