---
paths:
  - "**/*"
---
# 通用设计模式

- Controller、Service、Repository 分层清晰。
- 业务逻辑放在 Service。
- 数据访问放在 Repository。
- 请求和响应使用 DTO。
- 错误响应集中处理。
- 只有真实复杂度出现时才新增抽象。
