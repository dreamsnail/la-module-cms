# la-module-cms

la 框架的**内容管理（CMS）模块**，Maven 坐标 `com.kylin:la-cms`。

提供广告位、文章、栏目分类、专家、服务详情、功能模块、系统动态、收藏等内容型业务能力，
并配套一组面向 C 端/小程序的公开只读接口。

> 📖 **框架整体的快速上手、约定速查、4.0 变更说明，全部在 [`la-parent/README.md`](../la-parent/README.md)。**
> 本文档只讲这个模块自己的东西。第一次接触 la 框架请先读 la-parent 的 README。

---

## 版本兼容矩阵

| `la-cms` | 依赖的 `la-parent` | Spring Boot | JDK | 状态 |
|---|---|---|---|---|
| `4.0.x` / `4.0.0-SNAPSHOT` | `4.0.x` | 3.2.5 | 17 | **当前开发主线** |
| `3.3.0` / `3.3.0-SNAPSHOT` | `3.1.x` | 2.7.x | 8 | 维护中，仅安全 hotfix |
| `3.2.x` / `3.2.0-SNAPSHOT` | `3.0.x` | 2.7.x | 8 | 维护中，仅安全 hotfix |

跨行组合未经验证，不要混用。

> ⚠️ **3.x 的 CMS 有严重的权限缺失问题。** 管理端 Controller 的 `@SaCheckPermission`
> 注解在 3.x 里几乎全部被注释掉了 —— 也就是说任何登录用户都能调用 CMS 的增删改接口。
> 4.0 已全部补齐。**如果你在用 3.x 的 CMS，这是一个需要立刻评估的暴露面。**

---

## 引入方式

这是一个**库**，不是可独立启动的应用 —— 不带 `application.yml`，需要宿主应用提供全部配置。

```xml
<dependency>
    <groupId>com.kylin</groupId>
    <artifactId>la-cms</artifactId>
    <version>4.0.0-SNAPSHOT</version>
</dependency>
```

启动类里扫描 `com.kylin.cms` 包并注册 mapper：

```java
@SpringBootApplication
@MapperScan(basePackages = {"com.kylin.cms.mapper", "com.yourcompany.mapper"})
public class YourApplication {

    public static void main(String[] args) {
        SpringApplication.run(YourApplication.class, args);
    }

    @Configuration
    @ComponentScan(basePackages = {"com.kylin.cms"})
    public static class CmsConfig {
    }
}
```

`la-cms` **不依赖 `la-system`**，可以单独引入。但注意：

- 权限校验依赖 Sa-Token 的 `StpInterface` 实现。`la-system` 提供了 `StpInterfaceImpl`；
  如果不引 `la-system`，需要自己实现一个，否则所有 `@SaCheckPermission` 都拿不到权限。
- 文件上传依赖 `la-common-oss`（已作为传递依赖引入），需要配置 `la.oss.*`。

> ⚠️ **`la-cms` 会额外拉进 Sentinel。** 它的 pom 里有一条 active 的
> `spring-cloud-starter-alibaba-sentinel` 依赖（`la-system` 没有），
> 传递引入约 15 个 `com.alibaba.csp:sentinel-*` jar。
> 这是早期微服务形态的遗留（同一个 pom 里的 Nacos 依赖已经注释掉了，Sentinel 这条漏了），
> 代码里并没有实际使用。如果你的项目不需要 Sentinel，引入时可以 `<exclusions>` 掉：
>
> ```xml
> <dependency>
>     <groupId>com.kylin</groupId>
>     <artifactId>la-cms</artifactId>
>     <version>4.0.0-SNAPSHOT</version>
>     <exclusions>
>         <exclusion>
>             <groupId>com.alibaba.cloud</groupId>
>             <artifactId>spring-cloud-starter-alibaba-sentinel</artifactId>
>         </exclusion>
>     </exclusions>
> </dependency>
> ```

---

## 数据库

建表由 **Flyway** 管理，迁移脚本打在 jar 里（`classpath:db/migration`），应用启动时自动执行：

- `V2026.09.06.002__cms_baseline.sql` — 8 张 `cms_*` 表（**只有表结构，不含种子数据**）

涉及的表：`cms_ad`、`cms_article`、`cms_category`、`cms_expert`、
`cms_module`、`cms_service_detail`、`cms_trend`、`cms_favorite`。

> 4.0 起已删除过期的手工维护脚本 `docs/*.sql`，不要再找它们。

---

## 接口一览

### 管理端（需登录 + 权限）

| Controller | 路径前缀 | 说明 |
|---|---|---|
| `AdController` | `/cms/ad` | 广告位 |
| `ArticleController` | `/cms/article` | 文章 |
| `CategoryController` | `/cms/category` | 栏目分类（树形） |
| `ExpertController` | `/cms/expert` | 专家 |
| `ModuleController` | `/cms/module` | 功能模块 |
| `ServiceDetailController` | `/cms/service` | 服务详情 |
| `TrendController` | `/cms/trend` | 系统动态 |
| `FavoriteController` | `/cms/favorite` | 收藏 |
| `UploadController` | `/oss` | 文件上传 |

### 公开只读（`@SaIgnore`，面向 C 端/小程序）

`OpenApiController`，路径前缀 `/app/cms`：

```
GET  /app/cms/ad                              广告位
GET  /app/cms/module/{position}               按位置取功能模块
GET  /app/cms/category/{parentId}             栏目分类
GET  /app/cms/article                         文章详情
GET  /app/cms/article/list                    文章列表
GET  /app/cms/article/{parentId}/list/home    首页文章
GET  /app/cms/article/{parentId}/list/hot     热门文章
GET  /app/cms/expert/list                     专家列表
GET  /app/cms/expert/list/home                首页专家
GET  /app/cms/expert/{expertId}               专家详情
GET  /app/cms/serviceDetail/list              服务列表
GET  /app/cms/serviceDetail/list/home         首页服务
GET  /app/cms/serviceDetail/{serviceDetailId} 服务详情
GET  /app/cms/trends/latest                   最新动态
POST /app/cms/favorite/add                    添加收藏
GET  /app/cms/favorite/check                  是否已收藏
GET  /app/cms/favorite/list                   我的收藏
```

> 🔒 **公开接口里的用户身份一律取 `SecurityUtils.getUserId()`，绝不能信任前端传的 `userId`。**
> 收藏相关的三个接口就是典型：4.0 修过一个真实越权漏洞（IDOR）——
> `FavoriteController` 的管理端接口既没有权限注解、`userId` 又由前端传入，
> 任何登录用户都能读写他人的收藏数据。修复见 commit `ac08aa6`。

### 权限码

命名规则 `cms:<实体>:<动作>`：

```
cms:ad:{list,query,add,edit,remove}
cms:article:{list,query,add,edit,remove}
cms:category:{list,query,add,edit,remove}
cms:expert:{list,query,add,edit,remove}
cms:module:{list,query,add,edit,remove}
cms:serviceDetail:{list,query,add,edit,remove}
cms:trend:{list,query,add,edit,remove}
cms:favorite:{list,add,remove}
```

> ⚠️ **`cms:serviceDetail:*` 与历史种子数据里的 `cms:service:list` 命名不一致。**
> 代码用的是 `serviceDetail`，但旧种子菜单里只有 `cms:service:list` 一条（且是软删除状态），
> 在那套数据下这个权限码无论如何都授权不了。需要先确定哪边是权威命名再统一，目前尚未处理。

---

## 模块特有的注意点

### 文章的父子结构

`Article` 通过 `parentId` 支持"专栏 → 文章"的两级结构，
公开接口里的 `/article/{parentId}/list/home`、`/list/hot` 都是按这个字段过滤的。

### 分类是树形

`Category` 继承 `TreeEntity`，父子层级的维护全部由 `TreeServiceImpl` 处理。

> 3.x 里 `CategoryController.list()` 用"假分页包装真树"（把整棵树塞进一个 Page 对象，
> total 是错的），4.0 已修正。

### 图片字段惯例

实体里的图片字段是成对的 `xxxUrl` + `xxxFileId`（展示地址 + 对象存储 key），
后者用于后续删除/引用。新增图片字段请沿用这个惯例。

### 收藏的并发幂等

`Favorite.addFavorite` 在 3.x 里是"先查存在再插入"，两步之间有竞态窗口，
并发下会产生重复收藏记录。4.0 已改为依赖唯一索引 + 捕获冲突的幂等实现。

---

## 待整理

本仓库根目录目前散落着 9 个功能说明 markdown（收藏功能说明/架构图/API测试/更新说明、
专家管理模块说明、服务详情模块说明、文章父类ID功能说明、功能验收清单等），
内容有重叠且部分已随 4.0 改造过期。建议整合进本 README 后清理，目前**暂未删除**。
阅读时请以代码和本 README 为准。
