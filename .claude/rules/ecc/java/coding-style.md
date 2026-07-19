---
paths:
  - "**/*.java"
---
# Java 编码规则

- 保持 Java 8 兼容。
- 不使用 record、`var`、`List.of`、`Map.of`、switch expression 或 text block。
- 使用构造器注入，不使用字段注入。
- 值对象和依赖字段尽量 `final`。
- finder 方法可以返回 `Optional`，但不要把 `Optional` 作为字段或参数。
- 优先清晰代码，不写炫技 stream。
