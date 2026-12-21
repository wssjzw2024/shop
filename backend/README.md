# Shop backend

商品浏览接口的 Spring Boot MVP。当前商品由 `ProductService` 中的内存模拟数据提供。

## 运行

需要 JDK 21 和 Maven 3.6.3 或更新版本。

```powershell
mvn spring-boot:run
```

## 接口

- `GET /api/products` 返回商品列表。
- `GET /api/products/{id}` 返回指定商品，商品不存在时返回 HTTP 404。

本地 Vue 开发服务器 `http://localhost:5173` 可通过 CORS 访问这些 GET 接口。
