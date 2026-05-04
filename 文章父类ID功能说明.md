# 文章父类ID功能说明

## 功能概述

为文章管理模块添加了 `parentId` 父类ID字段，支持按分类层级查询文章。该功能允许先查询大类，再查询子类下的所有文章。

## 修改内容

### 1. 实体类修改

**文件：** `Article.java`

- 添加了 `parentId` 字段（Long类型）
- 添加了对应的Excel注解

```java
/** 父类ID */
@Excel(name = "父类ID")
private Long parentId;
```

### 2. 数据库映射修改

**文件：** `ArticleMapper.xml`

- 在 `ArticleResult` resultMap 中添加了 `parent_id` 字段映射
- 新增了两个查询方法的SQL实现：
  - `selectByParentId`: 根据父类ID查询文章
  - `selectByCategoryAndChildren`: 根据分类ID及其子分类查询文章

### 3. Mapper接口修改

**文件：** `ArticleMapper.java`

- 添加了两个新的查询方法：
  - `selectByParentId(Long parentId)`: 根据父类ID查询所有子分类下的文章
  - `selectByCategoryAndChildren(String categoryId)`: 根据分类ID及其子分类查询文章

### 4. 服务层修改

**文件：** `ArticleService.java`

- 添加了三个新的业务方法：
  - `getByParentId(Long parentId)`: 根据父类ID查询文章
  - `getByCategoryAndChildren(String categoryId)`: 根据分类ID及其子分类查询文章
  - `getArticlesByCategory(String categoryId, boolean includeChildren)`: 根据分类层级查询文章

### 5. 控制器修改

**文件：** `ArticleController.java`

- 在原有的 `list` 方法中添加了对 `parentId` 的查询条件支持
- 新增了三个REST接口：
  - `GET /cms/article/listByParentId/{parentId}`: 根据父类ID查询文章
  - `GET /cms/article/listByCategoryAndChildren/{categoryId}`: 根据分类ID及其子分类查询文章
  - `GET /cms/article/listByCategory/{categoryId}?includeChildren=true`: 根据分类层级查询文章

### 6. 数据库结构修改

**文件：** `update_article_table_add_parent_id.sql`

- 为 `cms_article` 表添加 `parent_id` 字段
- 创建相关索引以提高查询性能

## API接口说明

### 1. 根据父类ID查询文章

```http
GET /cms/article/listByParentId/{parentId}
```

**参数：**
- `parentId`: 父类ID（路径参数）

**返回：** 该父类下所有文章的列表

### 2. 根据分类ID及其子分类查询文章

```http
GET /cms/article/listByCategoryAndChildren/{categoryId}
```

**参数：**
- `categoryId`: 分类ID（路径参数）

**返回：** 该分类及其所有子分类下的文章列表

### 3. 根据分类层级查询文章

```http
GET /cms/article/listByCategory/{categoryId}?includeChildren=true
```

**参数：**
- `categoryId`: 分类ID（路径参数）
- `includeChildren`: 是否包含子分类，默认为true（查询参数）

**返回：** 根据参数决定是否包含子分类的文章列表

### 4. 原有列表查询接口增强

```http
GET /cms/article/list?parentId=123
```

**新增参数：**
- `parentId`: 父类ID（查询参数）

## 使用场景

1. **大类查询：** 查询某个大分类下的所有文章（包含子分类）
2. **精确查询：** 只查询特定分类下的文章（不包含子分类）
3. **层级浏览：** 支持分类树形结构的文章浏览
4. **管理后台：** 支持按父类ID进行文章管理和筛选

## 数据库执行

请执行以下SQL脚本来更新数据库结构：

```bash
mysql -u username -p database_name < docs/update_article_table_add_parent_id.sql
```

## 注意事项

1. 执行数据库脚本前请备份数据
2. `parentId` 字段允许为空，兼容现有数据
3. 新增的索引会提高查询性能，但会占用额外存储空间
4. 所有查询都会自动过滤掉状态为非正常和不显示的文章

## 版本信息

- **修改时间：** 2023-10-30
- **修改人：** wuhao
- **版本：** 1.0.0
