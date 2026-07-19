# Codex 项目指令

这是一个偏生产风格的 Java 8 Spring Boot 后端小项目，用来演练 AI 编码工具的日常开发工作流。

## 技术栈

- Java 8
- Spring Boot 2.7.x
- Maven
- JUnit 5 + AssertJ
- Mockito + MockMvc
- JaCoCo

## 项目级配置

本项目使用 `.codex/` 目录组织项目级指令：

- Rules：`.codex/rules/` — common 通用规则 + java 专属规则
- Skills：`.codex/skills/` — Spring Boot、Java、JPA/Postgres、API 设计、安全审查、验证流程
- Agents：`.codex/agents/` — planner、tdd-guide、java-reviewer、code-reviewer、security-reviewer 等
- Commands：`.codex/commands/` — plan、code-review、build-fix、quality-gate、test-coverage、update-docs

在开始任何任务前，先阅读 `.codex/rules/` 中相关的规则文件。

## 必须遵守的工作流

做功能开发时：

1. 先阅读现有代码。
2. 先给出简短实现计划。
3. 先写或更新测试，再写实现。
4. 只实现当前需求需要的最小有效改动。
5. 运行 `mvn test` 或 `mvn verify`。
6. 做代码质量和安全审查。
7. 如果 API 行为或演练流程变化，同步更新文档。

## 架构规则

- Controller 只处理 HTTP 入参、状态码和响应。
- Service 承载业务逻辑。
- Repository 承载持久化逻辑。
- DTO 使用 Bean Validation。
- API 响应统一使用 `ApiResponse<T>`。
- 只使用构造器注入。
- 保持 Java 8 兼容性。不要使用 record、`var`、`List.of` 或 switch expression。

## 安全规则

- 不要硬编码密钥。
- 所有外部输入都要校验。
- 不要把用户输入拼接进 SQL。
- API 响应不要暴露堆栈信息。
- 日志不要打印密码、token 或个人敏感信息。

## Java 约束

- 保持 Java 8 兼容。
- 不使用 record、`var`、`List.of`、`Map.of`、switch expression 或 text block。
- 字段尽量 `final`。
- 优先构造器注入，不使用字段注入。
- finder 方法可以返回 `Optional`，但不要把 `Optional` 作为字段或参数。
- 公共 API 不返回可变集合。

## 测试规范

- 使用 JUnit 5 + AssertJ。
- Service 测试使用 Mockito。
- Controller 测试使用 MockMvc。
- 新功能先写测试，再写实现。
- 成功路径和失败路径都要覆盖。
- 修 bug 时补回归测试。

## 验证命令

```powershell
mvn test
mvn verify
```

## Git 工作流

- 提交信息使用 conventional commits 风格。
- 提交描述使用中文，格式为 `<type>(<scope>): <中文描述>`。
- 常用类型：
  - `feat`：新增功能。
  - `fix`：修复缺陷或错误行为。
  - `refactor`：不改变行为的代码重构。
  - `docs`：文档变更。
  - `test`：测试变更。
  - `chore`：维护性改动。
- 提交前必须有真实验证输出。
- 不要使用破坏性 git 命令（如 `git reset --hard`、`git push --force`）除非用户明确要求。

## 当前项目状态

- Task API 没有认证鉴权（演练项目刻意简化）。
- 使用内存 Repository，未接入数据库。
- 向生产演进时需要补充 Spring Security、数据库持久化和限流。
