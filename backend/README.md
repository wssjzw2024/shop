# Shop backend

商品浏览接口的 Spring Boot 单体后端。商品数据通过 MyBatis-Plus 从 MySQL 读取。

## 环境

需要 JDK 21、Maven 3.6.3 或更新版本，以及运行中的 MySQL。

## 初始化数据库

新数据库执行初始化脚本，创建 `shop` 数据库、`category` 和 `product` 表，并写入三条示例分类与商品：

```bash
mysql -u root -p < src/main/resources/db/init.sql
```

脚本可重复执行，已存在的示例商品会按 `id` 更新。

已经通过旧版初始化脚本创建数据库的环境，需要先备份数据库，再执行一次商品分类外键迁移：

```bash
mysql -u root -p < src/main/resources/db/migration/V2__product_category_id.sql
```

迁移会按原商品分类名称补齐分类记录、回填 `category_id`，随后建立外键并移除旧文本字段 `category`。

## 运行

通过环境变量传入数据库连接信息：

```bash
DB_USERNAME=root DB_PASSWORD=你的密码 mvn spring-boot:run
```

可配置的环境变量：

- `DB_URL`：JDBC 地址，默认 `jdbc:mysql://localhost:3306/shop?...`
- `DB_USERNAME`：数据库用户名，默认 `root`
- `DB_PASSWORD`：数据库密码，默认空字符串

## 测试

测试使用 H2 内存数据库，不依赖本机 MySQL：

```bash
mvn test
```

## 接口

- `GET /api/products` 返回商品列表。
- `GET /api/products?page=1&size=10&keyword=帆布&categoryId=1` 返回按商品 ID 排序的分页结果，支持商品名称关键词和分类 ID 筛选。商品带有 `categoryId` 和分类名称 `category`。筛选在分页前执行，`total` 和 `totalPages` 也只统计匹配商品。提供其中一个分页参数时，另一个分别默认取 `page=1` 或 `size=10`。页码从 1 开始，每页最多 100 条，搜索词最多 100 个字符，分类 ID 必须为正整数。参数无效时返回 HTTP 400。合法页码超出总页数时，`items` 为空数组。
- `GET /api/categories` 返回分类对象列表，字段为 `id` 和 `name`。
- `GET /api/products/{id}` 返回指定商品，商品不存在时返回 HTTP 404。

本地 Vue 开发服务器 `http://localhost:5173` 可通过 CORS 访问这些 GET 接口。
