---
paths:
  - "**/*.java"
---
# Java 测试规则

- 使用 JUnit 5。
- 使用 AssertJ 编写可读断言。
- Service 测试使用 Mockito。
- Controller 测试使用 MockMvc。
- 接入数据库后使用 `@DataJpaTest` 或 Testcontainers。
- 测试名应说明场景和预期行为。
