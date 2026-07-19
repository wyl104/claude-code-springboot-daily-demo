---
paths:
  - "**/*.java"
---
# Java 安全规则

- DTO 使用 Bean Validation。
- 不要直接返回异常堆栈。
- 不要记录密码、token、密钥或个人敏感数据。
- 如果接入数据库，必须使用参数化查询或 ORM。
- 如果接入认证，优先使用 Spring Security。
