---
description: 检查测试覆盖和缺失场景，适合功能完成后使用。
argument-hint: 可选：指定模块或类
---

# 测试覆盖检查

## 步骤

1. 运行 `mvn verify` 生成 JaCoCo 报告。
2. 查看 service、controller 和异常路径覆盖。
3. 指出缺失的成功路径、失败路径和边界条件。
4. 给出下一步补测建议。
