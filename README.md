# 🎓 高校社团活动管理系统 (School Club System)

基于 Spring Boot 和 Vue.js 构建的高校社团活动管理系统，提供从社团管理、活动发布到学生报名的一站式解决方案。作为个人全栈实战项目，旨在解决高校社团活动信息分散、报名统计繁琐的问题。

## 🛠 技术栈
- 后端: Java 8, Spring Boot 2.3, MyBatis-Plus, Maven
- 数据库: MySQL 8.0, Druid 连接池
- 前端: Vue.js 2.x, Element UI, Axios
- 架构: 前后端分离, RESTful API

## ✨ 核心功能
- 权限管理: 支持多角色（学生、社团管理员、系统管理员）的权限隔离与访问控制
- 社团与活动管理: 社团信息的增删改查，活动状态流转（草稿/待审核/已发布/进行中/已结束）
- 报名与签到: 支持学生在线报名活动、取消报名及现场签到
- 互动交流: 提供活动评论区与系统级消息通知
- 全局异常处理: 通过统一返回结构与异常拦截增强接口一致性

## 🚀 快速启动
1. 数据库准备  
   在 MySQL 中创建数据库 `user_db1`，并执行 `src/main/resources/sql/schema.sql` 初始化表结构和数据。
2. 修改配置  
   在 `src/main/resources/application.yml` 中修改数据库的 `username` 和 `password`，确保与本地环境一致。
3. 启动后端  
   方式一：在项目根目录执行 `mvn spring-boot:run`  
   方式二：运行 `src/main/java/com/schoolclub/SchoolClubApplication.java` 的 `main` 方法
4. 访问系统  
   浏览器打开 `http://localhost:8080/index.html`

## 👤 测试账号
- 系统管理员：`admin` / `123456`
- 社团管理员：`club_admin` / `123456`
- 学生账号：`student1` / `123456`

