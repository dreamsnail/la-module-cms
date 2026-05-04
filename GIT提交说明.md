# Git 提交说明

## 本次开发内容

新增文章和专家收藏功能

## 提交建议

### 方式 1: 分批提交（推荐）

```bash
# 1. 提交数据库脚本
git add la-cms/docs/create_favorite_table.sql
git add la-cms/docs/init.sql
git commit -m "feat: 添加收藏表数据库脚本"

# 2. 提交实体类和Mapper
git add la-cms/src/main/java/com/kylin/cms/entity/Favorite.java
git add la-cms/src/main/java/com/kylin/cms/mapper/FavoriteMapper.java
git add la-cms/src/main/resources/mapper/FavoriteMapper.xml
git commit -m "feat: 添加收藏功能实体类和Mapper层"

# 3. 提交Service层
git add la-cms/src/main/java/com/kylin/cms/service/FavoriteService.java
git commit -m "feat: 添加收藏功能Service层"

# 4. 提交Controller层
git add la-cms/src/main/java/com/kylin/cms/controller/FavoriteController.java
git add la-cms/src/main/java/com/kylin/cms/controller/ArticleController.java
git add la-cms/src/main/java/com/kylin/cms/controller/ExpertController.java
git commit -m "feat: 添加收藏功能Controller层接口"

# 5. 提交文档
git add *.md
git commit -m "docs: 添加收藏功能相关文档"
```

### 方式 2: 一次性提交

```bash
# 添加所有新增和修改的文件
git add la-cms/docs/create_favorite_table.sql
git add la-cms/docs/init.sql
git add la-cms/src/main/java/com/kylin/cms/entity/Favorite.java
git add la-cms/src/main/java/com/kylin/cms/mapper/FavoriteMapper.java
git add la-cms/src/main/resources/mapper/FavoriteMapper.xml
git add la-cms/src/main/java/com/kylin/cms/service/FavoriteService.java
git add la-cms/src/main/java/com/kylin/cms/controller/FavoriteController.java
git add la-cms/src/main/java/com/kylin/cms/controller/ArticleController.java
git add la-cms/src/main/java/com/kylin/cms/controller/ExpertController.java
git add *.md

# 提交
git commit -m "feat: 新增文章和专家收藏功能

- 新增收藏表 cms_favorite
- 实现收藏/取消收藏功能
- 支持检查收藏状态
- 支持统计收藏数量
- 支持查询用户收藏列表
- 防止重复收藏
- 完善相关文档"
```

## 提交信息模板

```
feat: 新增文章和专家收藏功能

功能描述:
- 用户可以收藏/取消收藏文章和专家
- 支持检查收藏状态和统计收藏数量
- 支持分页查询用户收藏列表
- 通过唯一索引防止重复收藏

技术实现:
- 新增 cms_favorite 表存储收藏数据
- 实现 FavoriteService 提供核心业务逻辑
- 在 ArticleController 和 ExpertController 中添加收藏接口
- 新增 FavoriteController 提供通用收藏接口

文件变更:
新增:
- la-cms/docs/create_favorite_table.sql
- la-cms/src/main/java/com/kylin/cms/entity/Favorite.java
- la-cms/src/main/java/com/kylin/cms/mapper/FavoriteMapper.java
- la-cms/src/main/resources/mapper/FavoriteMapper.xml
- la-cms/src/main/java/com/kylin/cms/service/FavoriteService.java
- la-cms/src/main/java/com/kylin/cms/controller/FavoriteController.java
- 收藏功能相关文档 5 个

修改:
- la-cms/docs/init.sql
- la-cms/src/main/java/com/kylin/cms/controller/ArticleController.java
- la-cms/src/main/java/com/kylin/cms/controller/ExpertController.java
```

## 查看变更

```bash
# 查看所有变更
git status

# 查看具体修改内容
git diff la-cms/src/main/java/com/kylin/cms/controller/ArticleController.java
git diff la-cms/src/main/java/com/kylin/cms/controller/ExpertController.java
git diff la-cms/docs/init.sql
```

## 推送到远程

```bash
# 推送到远程分支
git push origin 3.0.x

# 如果需要创建新分支
git checkout -b feature/favorite-function
git push origin feature/favorite-function
```

## 注意事项

1. 提交前请确保代码已编译通过
2. 提交前请确保已执行数据库脚本
3. 建议先在测试环境验证功能正常
4. 文档文件可以单独提交或与代码一起提交
5. 如果团队有 Code Review 流程，请创建 Pull Request

## Conventional Commits 规范

本次提交遵循 Conventional Commits 规范：

- `feat`: 新功能
- `fix`: 修复 bug
- `docs`: 文档更新
- `style`: 代码格式调整
- `refactor`: 重构
- `test`: 测试相关
- `chore`: 构建/工具相关

## 提交检查清单

- [x] 代码编译通过，无语法错误
- [x] 数据库脚本已创建
- [x] 核心功能已实现
- [x] 接口设计合理
- [x] 文档完善
- [ ] 单元测试（建议后续补充）
- [ ] 集成测试（建议后续补充）
- [ ] 代码审查（根据团队流程）
