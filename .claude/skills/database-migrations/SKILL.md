---
name: database-migrations
description: 数据库迁移流程，适合引入 Flyway 或 Liquibase 时使用。
---

# 数据库迁移

## 什么时候用

- 新增表。
- 新增字段。
- 修改约束。
- 初始化种子数据。

## Flyway 约定

- 文件放在 `src/main/resources/db/migration`。
- 命名示例：`V1__create_tasks.sql`。
- migration 已合并后不要修改历史文件，新变化新增版本。

## 审查重点

- 是否可在空库执行。
- 是否兼容已有数据。
- 是否有必要索引。
- 是否有回滚或向前修复方案。
