---
name: java-coding-standards
description: Java 8 编码规范，适合写 Java 代码、审查兼容性和保持可维护性。
---

# Java 编码规范

## 本项目硬性约束

- 使用 Java 8。
- 不使用 record、`var`、`List.of`、`Map.of`、switch expression 或 text block。
- 字段尽量 `final`。
- 优先构造器注入。
- finder 方法可以返回 `Optional`。
- 公共 API 不返回可变集合。

## 命名约定

- 类名：`PascalCase`。
- 方法、字段、变量：`camelCase`。
- 常量：`SCREAMING_SNAKE_CASE`。

## 审查重点

- 是否有过深嵌套。
- 是否有重复逻辑。
- 是否有无意义抽象。
- 是否有未测试的业务分支。
