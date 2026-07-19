---
paths:
  - "**/*.java"
---
# Java 模式规则

- Controller 不写业务逻辑。
- Service 不直接处理 HTTP 细节。
- Repository 不做业务判断。
- DTO 和领域对象分开。
- 异常用领域异常表达，再由统一异常处理器转为 API 响应。
