# acme-backend

ACME 项目后端服务骨架，Spring Boot 3.3 + Java 17 + Maven。

## 技术选型

| 项 | 选择 | 说明 |
| --- | --- | --- |
| JDK | Java 17 (LTS) | 当前 LTS，Spring Boot 3.x 最低要求 |
| 框架 | Spring Boot 3.3.7 | Web + Validation + Actuator |
| 构建 | Maven（自带 `mvnw` 包装器） | 统一 Maven 3.9.x，CI 无需预装 |
| 测试 | JUnit 5 + MockMvc + AssertJ | `spring-boot-starter-test` |
| 错误模型 | RFC 9457 `ProblemDetail` | 统一异常出口 |

数据访问层（MyBatis-Plus / JPA）暂未引入：需要先确认数据库类型与连接方式，避免骨架启动依赖外部中间件。

## 目录结构

```
src/main/java/com/acme
├── AcmeApplication.java             启动类
├── common/error/
│   └── GlobalExceptionHandler.java  统一异常处理（ProblemDetail）
└── system/web/
    └── SystemController.java        探活接口
src/main/resources/application.yml   配置
src/test/java/com/acme              单元/集成测试
```

## 启动

```bash
# 编译 + 测试
./mvnw clean verify

# 本地启动（默认 8080 端口，可用 SERVER_PORT 覆盖）
./mvnw spring-boot:run

# 或打包后运行
./mvnw clean package
java -jar target/acme-backend-0.1.0-SNAPSHOT.jar
```

## 验证

```bash
# 业务探活接口
curl -s http://localhost:8080/api/v1/system/health
# {"status":"UP","application":"acme-backend","version":"0.1.0-SNAPSHOT","timestamp":"..."}

# Actuator 健康检查
curl -s http://localhost:8080/actuator/health
# {"status":"UP"}
```

## 后续计划

- 确认数据库后接入持久层与 Flyway 迁移脚本。
- 引入 springdoc-openapi 输出接口文档。
- 补充统一返回结构、鉴权（Spring Security）与多环境配置。
