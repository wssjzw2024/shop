# 电商学习项目

这是一个用于学习电商业务流程、前端开发、后端开发和软件架构的练习项目。项目会从简单的商品展示开始，逐步扩展到购物车、订单、支付、库存和后台管理。

## 技术栈

前端使用 Vue 3、TypeScript、Vite、Vue Router、Pinia、Element Plus 和 Axios。后端使用 Java 17+、Spring Boot 3、Spring Security、MyBatis-Plus、Maven 和 MySQL 8，Redis 在后续阶段引入。

## 项目结构

```text
shop/
├─ shop-web/       # Vue 前端
├─ shop-server/    # Spring Boot 后端
├─ AGENTS.md       # AI 协作和项目开发约定
├─ .gitignore
└─ README.md
```

## 学习路线

项目将电商业务学习与架构演进结合，依次从前端原型、单体交易闭环、模块化单体，推进到微服务拆分和治理。每个大阶段从最小 MVP 开始，再通过小步迭代增加功能。各阶段的迭代顺序、完成标准和进度记录见 [ROADMAP.md](ROADMAP.md)。

## 本地开发

前端和后端目录创建后，在对应目录安装依赖并启动项目。具体命令会在项目初始化后补充。

数据库连接信息等本地配置应放在环境配置或本地配置文件中，不要提交真实密码和密钥。

详细编码规范、接口约定和验证要求见 `AGENTS.md`。
