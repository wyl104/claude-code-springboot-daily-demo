---
name: jpa-patterns
description: JPA/Hibernate 模式，适合把内存 Repository 演进为数据库持久化时使用。
---

# JPA 模式

## 什么时候用

- 增加 Entity。
- 改用 Spring Data JPA。
- 增加 Repository 查询。
- 处理事务、懒加载、N+1 或分页。

## 建议

- Entity 不直接返回给 Controller。
- DTO 和 Entity 分开。
- 写操作事务放在 Service 层。
- 查询分页使用 `Pageable`。
- 避免在循环里触发懒加载查询。

## 测试

接入数据库后，增加 `@DataJpaTest` 或 Testcontainers 集成测试。
