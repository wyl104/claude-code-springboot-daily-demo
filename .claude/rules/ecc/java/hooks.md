---
paths:
  - "**/*.java"
  - "pom.xml"
---
# Java Hooks 规则

- Java 项目推荐用 `mvn test` 或 `mvn verify` 作为主要验证。
- 本 demo 的 hook 只是演示密钥写入拦截。
- 不要依赖 hook 替代编译和测试。
