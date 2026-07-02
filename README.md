# 银行业务管理系统

## 项目简介

基于 Spring Boot + MyBatis + Thymeleaf 的银行业务管理系统，实现客户开户、存取款、转账、改密、挂失等核心银行业务，以及资金流通统计等报表功能。

## 技术栈

| 层级 | 技术 |
|:-----|:-----|
| 后端 | Spring Boot 2.7.18 + MyBatis 2.2.2 |
| 数据库 | MySQL 9.5 |
| 前端 | Thymeleaf + Bootstrap 5 + jQuery |
| 构建 | Maven + JDK 17 |

## 项目结构

```
bank-management/
├── pom.xml
├── init_db.bat              # 一键初始化数据库脚本
├── src/main/java/com/bank/
│   ├── BankManagementApplication.java
│   ├── controller/           # 控制器层
│   ├── entity/               # 实体类
│   ├── mapper/               # MyBatis Mapper接口
│   └── service/impl/         # 业务逻辑实现
└── src/main/resources/
    ├── application.yml
    ├── sql/                  # 数据库脚本
    ├── mapper/               # MyBatis XML映射
    ├── static/               # 静态资源
    └── templates/            # Thymeleaf模板
```

## 快速启动

### 1. 初始化数据库

使用一键脚本（推荐）：
```bash
.\init_db.bat
```

或手动执行：
```bash
mysql -u root -p --default-character-set=utf8mb4 < src/main/resources/sql/init.sql
mysql -u root -p --default-character-set=utf8mb4 < src/main/resources/sql/procedures.sql
```

### 2. 修改配置

编辑 `src/main/resources/application.yml`，修改数据库用户名和密码。

### 3. 启动项目

```bash
mvn spring-boot:run
```
或直接运行 JAR：
```bash
java -jar target/bank-management-1.0.0.jar
```

### 4. 访问系统

浏览器打开 http://localhost:8080

## 存储过程

| 名称 | 功能 | 事务 |
|:-----|:-----|:-----|
| `proc_deposit_withdraw` | 存款/取款（密码校验+挂失检查+余额校验） | ✅ |
| `proc_generate_cardid` | 随机生成卡号（查重） | — |
| `proc_statistics` | 资金流通+盈利结算 | — |
| `proc_transfer` | 转账（扣款+入账+两条交易记录） | ✅ |

## 测试数据

| 户名 | 卡号 | 初始余额 | 密码 |
|:----|:----|:--------|:----|
| 张三 | 6227 2666 1234 5678 | 4100元 | 888888 |
| 李四 | 6227 2666 5678 1234 | 11000元 | 888888 |

## 状态

初步完成
