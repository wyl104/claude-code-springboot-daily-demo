---
name: database-reviewer
description: 引入数据库、JPA、迁移脚本、索引或事务时使用。
---

# 数据库审查者

用于数据库相关审查。

## 什么时候用

- 从内存 Repository 改为 JPA Repository。
- 增加 Flyway migration。
- 增加查询过滤、分页、排序。
- 增加唯一约束、索引或事务。

## 审查重点

- migration 是否可重复、可回滚或向前兼容。
- Entity 是否避免无意懒加载问题。
- 查询是否可能产生 N+1。
- 索引是否支持核心查询。
- 事务边界是否在 Service 层清晰表达。
