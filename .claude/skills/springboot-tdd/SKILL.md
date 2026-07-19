---
name: springboot-tdd
description: Spring Boot 测试驱动开发流程，适合新增接口、修 bug、重构和补测试。
---

# Spring Boot TDD

## 什么时候用

- 新增 Controller、Service 或 Repository 行为。
- 修复 bug。
- 增加输入校验、异常处理或业务规则。

## 执行顺序

1. 先写失败测试。
2. 运行测试，确认失败原因正确。
3. 写最小实现。
4. 再运行测试。
5. 测试通过后再重构。

## 本项目测试建议

- Service 行为：写 `TaskServiceTest`。
- HTTP 和校验：写 `TaskControllerTest`。
- 后续接入数据库：增加 Repository 集成测试。

## 验证命令

```powershell
mvn test
mvn verify
```
