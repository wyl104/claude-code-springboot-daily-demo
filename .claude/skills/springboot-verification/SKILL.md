---
name: springboot-verification
description: Spring Boot 验证流程，适合完成改动前运行测试、构建和覆盖率检查。
---

# Spring Boot 验证

## 必跑命令

```powershell
mvn test
mvn verify
```

## 检查项

- 编译是否通过。
- 单元测试是否通过。
- Web 层测试是否通过。
- JaCoCo 报告是否生成。
- 文档是否需要同步。

## 报告要求

只根据真实命令输出报告状态。不要用“应该通过”替代实际验证。
