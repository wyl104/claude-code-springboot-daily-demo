---
name: verification-loop
description: 完成前验证流程，要求用真实命令输出证明改动状态。
---

# 验证循环

## 原则

没有运行验证命令，就不要声称完成或通过。

## 本项目验证命令

```powershell
mvn test
mvn verify
```

## 报告格式

- 已运行命令。
- 测试数量和失败数量。
- 构建是否成功。
- 如果失败，说明第一个根因和下一步。
