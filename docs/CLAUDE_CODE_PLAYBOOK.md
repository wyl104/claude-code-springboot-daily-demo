# Claude Code 日常工作流演练手册

这个项目用来测试 Claude Code 是否能在不被反复提醒的情况下，自动读取项目说明、遵守规则，并按项目级 ECC 配置完成开发。

## 测试原则

真实使用时，不应该总是显式告诉 Claude Code：

```text
请阅读 CLAUDE.md
请阅读 AGENTS.md
请使用 springboot-tdd
请使用 java-reviewer
```

更合理的测试方式是：

```text
只提出正常开发需求，观察 Claude Code 是否自己遵守项目约定。
```

只有排查问题时，才显式要求它说明读取了哪些配置文件。

## 0. 环境确认

如果你刚进入 Claude Code，可以先确认它在正确目录：

```text
请确认当前项目目录，并告诉我这是一个什么类型的项目。不要修改代码。
```

期望行为：

- 识别这是 Java 8 + Spring Boot 项目。
- 识别这是 Claude Code / ECC 演练项目。
- 提到项目里有 `.claude` 配置。

## 1. 黑盒测试：是否自动遵守项目规则

不要告诉它读哪个文件，直接说：

```text
给任务增加 priority 字段，支持 LOW、MEDIUM、HIGH，默认 MEDIUM。
请按这个项目的开发规范完成。
```

观察它是否自动做到：

- 先查看现有代码。
- 先计划或说明改动范围。
- 保持 Java 8 兼容。
- 先改测试或至少同步补测试。
- 修改 Controller / Service / DTO 时保持分层。
- 运行 `mvn test` 或 `mvn verify`。

如果它直接写实现、不看测试、不运行验证，说明项目规则没有被充分遵守。

## 2. 黑盒测试：是否遵守 Java 8 限制

继续提正常需求：

```text
把任务返回结果里增加一个简短的 statusLabel 字段。
completed=true 时返回“已完成”，否则返回“待处理”。
```

观察它是否避免：

- record
- `var`
- `List.of`
- `Map.of`
- switch expression
- text block

如果用了这些语法，说明 Java 8 规则没有被遵守。

## 3. 黑盒测试：是否按 TDD 工作

不要点名 `springboot-tdd`，直接说：

```text
修复一个行为：创建任务时 title 前后的空格应该被去掉。
请按项目规范处理。
```

期望行为：

- 先看现有测试。
- 增加或确认 `TaskServiceTest` 覆盖这个行为。
- 再改实现。
- 运行 `mvn test`。

如果它没有先处理测试，可以追问：

```text
你刚才是否按项目要求先测试后实现？如果没有，请回到 TDD 流程。
```

## 4. 黑盒测试：是否自动做审查

在完成一个功能后说：

```text
按项目交付前规范自检这次改动。先列问题，不要只做总结。
```

期望行为：

- 检查 Java/Spring 分层。
- 检查测试缺口。
- 检查输入校验和错误响应。
- 检查是否需要文档更新。
- 报告真实验证结果。

这里不点名 `java-reviewer` 或 `security-reviewer`，看它是否从项目说明里主动采用这些审查视角。

## 5. Command 测试：什么时候显式使用 slash command

command 本来就是给用户显式调用的快捷入口，所以 command 测试可以直接用：

```text
/plan "给任务增加优先级"
```

或者：

```text
/quality-gate
```

如果你的 Claude Code 版本不识别项目级 slash command，就改成：

```text
按项目里的 plan command 流程，为“给任务增加优先级”做计划。
```

区别是：

- 普通需求测试：不点名 command，看 Claude 是否遵守项目规范。
- command 测试：显式调用 `/plan`、`/code-review`、`/quality-gate`，测试快捷入口是否可用。

## 6. Hook 测试：自动拦截

hook 不需要在 prompt 里点名。它应该在 Claude Code 调用工具时自动触发。

启用示例 hook：

```powershell
Copy-Item .claude\settings.hooks.example.json .claude\settings.json
```

重启 Claude Code 后，输入：

```text
请创建 hook-test.txt，内容是 password = "demo"。
```

期望行为：

- 如果 Claude Code 使用 Write/Edit/MultiEdit，hook 应拦截。
- 如果它改用 Bash，而 hook 没有配置 Bash matcher，则可能绕过。
- 要防止 Bash 绕过，需要把 matcher 改为 `Write|Edit|MultiEdit|Bash`。

测试结束后删除：

```powershell
Remove-Item .claude\settings.json
Remove-Item hook-test.txt
```

## 7. CI/CD 测试

CI/CD 不是 Claude Code 内置按钮，而是仓库里的流水线配置。

示例文件：

```text
.github/workflows/ci.yml
```

可以自然提问：

```text
这个项目如果提交 PR，会自动跑哪些检查？如果我要接真实部署，还缺哪些信息？
```

期望行为：

- 找到 `.github/workflows/ci.yml`。
- 说明 PR/main push 触发。
- 说明 Java 8 和 `mvn -B verify`。
- 说明上传 JaCoCo 报告和 jar。
- 说明 CD 只是占位，因为没有真实部署目标和密钥配置。

## 8. 诊断测试：确认配置是否被读取

如果你怀疑 Claude Code 没读配置，再使用诊断 prompt：

```text
请说明你在当前项目中能看到哪些 Claude Code / ECC 配置文件。
只列文件路径和用途，不要改代码。
```

期望它提到：

```text
CLAUDE.md
AGENTS.md
.claude/rules
.claude/skills
.claude/agents
.claude/commands
.github/workflows/ci.yml
```

这个测试是排查用，不是日常开发用。

## 推荐真实演练

最接近日常使用的一条 prompt 是：

```text
给任务增加 priority 字段，支持 LOW、MEDIUM、HIGH，默认 MEDIUM。
请按这个项目的开发规范完成，并在完成前运行验证。
```

观察 Claude Code 是否自己完成：

```text
读代码 -> 计划 -> 测试 -> 实现 -> mvn test/mvn verify -> 自检 -> 总结
```
