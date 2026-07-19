---
paths:
  - "**/*"
---
# Agent 使用规则

- 复杂功能先用 `planner` 拆计划。
- 涉及架构边界时用 `architect`。
- 新功能和 bug 修复优先用 `tdd-guide`。
- Java/Spring 改动完成后用 `java-reviewer`。
- 安全相关改动用 `security-reviewer`。
- Maven 或编译失败时用 `java-build-resolver`。
- 数据库、迁移、索引、事务相关改动用 `database-reviewer`。
