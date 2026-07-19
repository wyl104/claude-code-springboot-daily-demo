# Claude Code 项目指令

这是一个偏生产风格的 Java 8 Spring Boot 后端小项目，用来演练 Claude Code 的日常编码工作流，以及 ECC 在项目级目录中的落地方式。

## 技术栈

- Java 8
- Spring Boot 2.7.x
- Maven
- JUnit 5
- Mockito
- MockMvc
- JaCoCo

## 项目级 ECC 范围

只使用 `.claude/` 目录下的项目级 ECC 子集：

- Rules：`.claude/rules/ecc/common`、`.claude/rules/ecc/java`
- Skills：`.claude/skills`
- Agents：`.claude/agents`
- Commands：`.claude/commands`

不要假设完整 ECC 都已安装。如果某个工作流需要缺失的 skill，请说明缺少哪个 skill，并用当前项目中最接近的本地说明继续完成任务。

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
- API 响应统一使用 `ApiResponse`。
- 只使用构造器注入。
- 保持 Java 8 兼容性。不要使用 record、`var`、`List.of` 或 switch expression。

## 安全规则

- 不要硬编码密钥。
- 所有外部输入都要校验。
- 不要把用户输入拼接进 SQL。
- API 响应不要暴露堆栈信息。
- 日志不要打印密码、token 或个人敏感信息。
