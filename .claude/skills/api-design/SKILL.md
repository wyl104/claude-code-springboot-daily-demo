---
name: api-design
description: REST API 设计说明，适合新增路径、分页、过滤、错误响应和统一响应结构。
---

# API 设计

## 本项目 API 风格

```text
GET    /api/tasks
GET    /api/tasks/{id}
POST   /api/tasks
PATCH  /api/tasks/{id}/complete
DELETE /api/tasks/{id}
```

## 响应结构

统一使用 `ApiResponse`：

```json
{
  "success": true,
  "data": {},
  "error": null
}
```

错误响应要包含稳定错误码和中文提示，不暴露堆栈。

## 设计原则

- 路径表达资源。
- 状态变化使用明确动作或 PATCH。
- DTO 做输入校验。
- Controller 不承载业务逻辑。
