# 收藏功能 API 测试文档

## 测试环境准备

1. 确保数据库已创建收藏表 `cms_favorite`
2. 确保有测试用户（userId）
3. 确保有测试文章（articleId）和测试专家（expertId）

## 测试用例

### 1. 文章收藏功能测试

#### 1.1 收藏文章

```bash
# 请求
POST http://localhost:8080/cms/article/favorite?userId=1&articleId=1

# 预期响应
{
  "code": 200,
  "msg": "收藏成功"
}

# 再次收藏同一文章
POST http://localhost:8080/cms/article/favorite?userId=1&articleId=1

# 预期响应
{
  "code": 500,
  "msg": "已经收藏过了"
}
```

#### 1.2 检查文章是否已收藏

```bash
# 请求
GET http://localhost:8080/cms/article/favorite/check?userId=1&articleId=1

# 预期响应（已收藏）
{
  "code": 200,
  "data": true
}

# 请求未收藏的文章
GET http://localhost:8080/cms/article/favorite/check?userId=1&articleId=999

# 预期响应（未收藏）
{
  "code": 200,
  "data": false
}
```

#### 1.3 获取文章收藏数量

```bash
# 请求
GET http://localhost:8080/cms/article/favorite/count/1

# 预期响应
{
  "code": 200,
  "data": 1
}
```

#### 1.4 取消收藏文章

```bash
# 请求
DELETE http://localhost:8080/cms/article/favorite?userId=1&articleId=1

# 预期响应
{
  "code": 200,
  "msg": "取消收藏成功"
}

# 再次检查是否已收藏
GET http://localhost:8080/cms/article/favorite/check?userId=1&articleId=1

# 预期响应（未收藏）
{
  "code": 200,
  "data": false
}
```

### 2. 专家收藏功能测试

#### 2.1 收藏专家

```bash
# 请求
POST http://localhost:8080/cms/expert/favorite?userId=1&expertId=1

# 预期响应
{
  "code": 200,
  "msg": "收藏成功"
}

# 再次收藏同一专家
POST http://localhost:8080/cms/expert/favorite?userId=1&expertId=1

# 预期响应
{
  "code": 500,
  "msg": "已经收藏过了"
}
```

#### 2.2 检查专家是否已收藏

```bash
# 请求
GET http://localhost:8080/cms/expert/favorite/check?userId=1&expertId=1

# 预期响应（已收藏）
{
  "code": 200,
  "data": true
}

# 请求未收藏的专家
GET http://localhost:8080/cms/expert/favorite/check?userId=1&expertId=999

# 预期响应（未收藏）
{
  "code": 200,
  "data": false
}
```

#### 2.3 获取专家收藏数量

```bash
# 请求
GET http://localhost:8080/cms/expert/favorite/count/1

# 预期响应
{
  "code": 200,
  "data": 1
}
```

#### 2.4 取消收藏专家

```bash
# 请求
DELETE http://localhost:8080/cms/expert/favorite?userId=1&expertId=1

# 预期响应
{
  "code": 200,
  "msg": "取消收藏成功"
}

# 再次检查是否已收藏
GET http://localhost:8080/cms/expert/favorite/check?userId=1&expertId=1

# 预期响应（未收藏）
{
  "code": 200,
  "data": false
}
```

### 3. 通用收藏接口测试

#### 3.1 获取用户所有收藏列表

```bash
# 收藏几个文章和专家
POST http://localhost:8080/cms/article/favorite?userId=1&articleId=1
POST http://localhost:8080/cms/article/favorite?userId=1&articleId=2
POST http://localhost:8080/cms/expert/favorite?userId=1&expertId=1

# 获取所有收藏
GET http://localhost:8080/cms/favorite/list?userId=1

# 预期响应
{
  "code": 200,
  "data": {
    "records": [
      {
        "id": 1,
        "userId": 1,
        "targetId": 1,
        "targetType": "expert",
        "createTime": "2025-10-28 10:00:00"
      },
      {
        "id": 2,
        "userId": 1,
        "targetId": 2,
        "targetType": "article",
        "createTime": "2025-10-28 09:59:00"
      },
      {
        "id": 3,
        "userId": 1,
        "targetId": 1,
        "targetType": "article",
        "createTime": "2025-10-28 09:58:00"
      }
    ],
    "total": 3,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

#### 3.2 获取用户文章收藏列表

```bash
# 请求
GET http://localhost:8080/cms/favorite/list?userId=1&targetType=article

# 预期响应（只返回文章收藏）
{
  "code": 200,
  "data": {
    "records": [
      {
        "id": 2,
        "userId": 1,
        "targetId": 2,
        "targetType": "article",
        "createTime": "2025-10-28 09:59:00"
      },
      {
        "id": 3,
        "userId": 1,
        "targetId": 1,
        "targetType": "article",
        "createTime": "2025-10-28 09:58:00"
      }
    ],
    "total": 2,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

#### 3.3 获取用户专家收藏列表

```bash
# 请求
GET http://localhost:8080/cms/favorite/list?userId=1&targetType=expert

# 预期响应（只返回专家收藏）
{
  "code": 200,
  "data": {
    "records": [
      {
        "id": 1,
        "userId": 1,
        "targetId": 1,
        "targetType": "expert",
        "createTime": "2025-10-28 10:00:00"
      }
    ],
    "total": 1,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 4. 通用收藏接口直接调用测试

#### 4.1 通过通用接口收藏文章

```bash
# 请求
POST http://localhost:8080/cms/favorite/add?userId=1&targetId=3&targetType=article

# 预期响应
{
  "code": 200,
  "msg": "收藏成功"
}
```

#### 4.2 通过通用接口取消收藏

```bash
# 请求
DELETE http://localhost:8080/cms/favorite/remove?userId=1&targetId=3&targetType=article

# 预期响应
{
  "code": 200,
  "msg": "取消收藏成功"
}
```

## Postman 测试集合

可以将以下 JSON 导入 Postman 进行批量测试：

```json
{
  "info": {
    "name": "CMS收藏功能测试",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "文章收藏",
      "item": [
        {
          "name": "收藏文章",
          "request": {
            "method": "POST",
            "url": {
              "raw": "{{baseUrl}}/cms/article/favorite?userId=1&articleId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "article", "favorite"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "articleId", "value": "1" }
              ]
            }
          }
        },
        {
          "name": "检查文章收藏状态",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/article/favorite/check?userId=1&articleId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "article", "favorite", "check"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "articleId", "value": "1" }
              ]
            }
          }
        },
        {
          "name": "获取文章收藏数量",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/article/favorite/count/1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "article", "favorite", "count", "1"]
            }
          }
        },
        {
          "name": "取消收藏文章",
          "request": {
            "method": "DELETE",
            "url": {
              "raw": "{{baseUrl}}/cms/article/favorite?userId=1&articleId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "article", "favorite"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "articleId", "value": "1" }
              ]
            }
          }
        }
      ]
    },
    {
      "name": "专家收藏",
      "item": [
        {
          "name": "收藏专家",
          "request": {
            "method": "POST",
            "url": {
              "raw": "{{baseUrl}}/cms/expert/favorite?userId=1&expertId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "expert", "favorite"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "expertId", "value": "1" }
              ]
            }
          }
        },
        {
          "name": "检查专家收藏状态",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/expert/favorite/check?userId=1&expertId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "expert", "favorite", "check"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "expertId", "value": "1" }
              ]
            }
          }
        },
        {
          "name": "获取专家收藏数量",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/expert/favorite/count/1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "expert", "favorite", "count", "1"]
            }
          }
        },
        {
          "name": "取消收藏专家",
          "request": {
            "method": "DELETE",
            "url": {
              "raw": "{{baseUrl}}/cms/expert/favorite?userId=1&expertId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "expert", "favorite"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "expertId", "value": "1" }
              ]
            }
          }
        }
      ]
    },
    {
      "name": "通用收藏接口",
      "item": [
        {
          "name": "获取用户所有收藏",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/favorite/list?userId=1",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "favorite", "list"],
              "query": [{ "key": "userId", "value": "1" }]
            }
          }
        },
        {
          "name": "获取用户文章收藏",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/favorite/list?userId=1&targetType=article",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "favorite", "list"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "targetType", "value": "article" }
              ]
            }
          }
        },
        {
          "name": "获取用户专家收藏",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/cms/favorite/list?userId=1&targetType=expert",
              "host": ["{{baseUrl}}"],
              "path": ["cms", "favorite", "list"],
              "query": [
                { "key": "userId", "value": "1" },
                { "key": "targetType", "value": "expert" }
              ]
            }
          }
        }
      ]
    }
  ],
  "variable": [
    {
      "key": "baseUrl",
      "value": "http://localhost:8080",
      "type": "string"
    }
  ]
}
```

## 数据库验证

测试过程中可以通过以下 SQL 语句验证数据：

```sql
-- 查看所有收藏记录
SELECT * FROM cms_favorite;

-- 查看某用户的收藏
SELECT * FROM cms_favorite WHERE user_id = 1;

-- 查看某文章的收藏数
SELECT COUNT(*) FROM cms_favorite WHERE target_id = 1 AND target_type = 'article';

-- 查看某专家的收藏数
SELECT COUNT(*) FROM cms_favorite WHERE target_id = 1 AND target_type = 'expert';

-- 检查用户是否收藏了某文章
SELECT COUNT(*) FROM cms_favorite WHERE user_id = 1 AND target_id = 1 AND target_type = 'article';
```

## 测试注意事项

1. 确保测试的 userId、articleId、expertId 在数据库中存在
2. 测试前可以清空收藏表：`TRUNCATE TABLE cms_favorite;`
3. 测试唯一索引约束：尝试插入重复的收藏记录
4. 测试并发场景：多个用户同时收藏同一文章/专家
5. 测试分页功能：创建大量收藏记录后测试分页查询
