# 高校实验室管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/47355) · [GitHub](https://github.com/ouyangxiaobai/university-lab-s2sh) · [Gitee](https://gitee.com/asdfasdasdfe/university-lab-s2sh)

系统使用 Struts、Spring 和 Hibernate，分别维护实验室、设备、使用记录及维修记录。t_laboratorylog 和 t_equipmentlog 可以用来核对场地及设备的使用情况。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 登录入口

![登录入口](docs/1.png)

### 实验室记录维护

![实验室记录维护](docs/2.png)

### 设备使用状态

![设备使用状态](docs/3.png)

### 业务记录查询

![业务记录查询](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 8 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE labManager_db CHARACTER SET utf8mb4;
USE labManager_db;
SOURCE schema.sql;
~~~

## 部署应用

将 src 和 config 加入类路径，以 WebContent 为 Web 根目录。编辑 [jdbc.properties](config/jdbc.properties)，确认数据库名大小写与连接地址一致。入口是 index.jsp。

建议使用隔离的 JDK 8、Tomcat 8.5 和 MySQL 5.7 环境。按文末清单补齐有权使用的依赖，将业务依赖放入 WEB-INF/lib。Servlet 和 JSP API 由容器提供。

若 Tomcat 使用 8080 端口，部署上下文设为 `/labManager`，访问 `http://localhost:8080/labManager/`。
请勿将本机数据库口令提交到仓库。

## 功能检查

设置角色和测试用户，登记实验室与设备。创建一次设备使用记录后检查状态，再新增一条维修记录并核对 t_repairlog。

## 原工程依赖清单

下列文件名从原工程提取，仅用于定位依赖，不包含二进制文件。旧工程可能同时保留同一组件的多个版本，部署前请核对兼容性。

~~~text
ECharts-2.1.8.jar
antlr-2.7.7.jar
asm-3.3.jar
asm-commons-3.3.jar
asm-tree-3.3.jar
c3p0-0.9.1.2.jar
com.springsource.net.sf.cglib-2.2.0.jar
com.springsource.org.aopalliance-1.0.0.jar
com.springsource.org.aspectj.weaver-1.6.8.RELEASE.jar
commons-collections-3.1.jar
commons-dbcp.jar
commons-fileupload-1.3.jar
commons-io-2.0.1.jar
commons-lang3-3.1.jar
commons-logging-1.1.3.jar
commons-pool.jar
dom4j-1.6.1.jar
freemarker-2.3.19.jar
gson-2.3.jar
hibernate-commons-annotations-4.0.2.Final.jar
hibernate-core-4.2.4.Final.jar
hibernate-jpa-2.0-api-1.0.1.Final.jar
javassist-3.15.0-GA.jar
jboss-logging-3.1.0.GA.jar
jboss-transaction-api_1.1_spec-1.0.1.Final.jar
json-2.2.1.jar
json-lib-2.3-jdk15.jar
json-lib-2.4-jdk15.jar
json-parser_fat.jar
json.jar
jsoup-1.8.1.jar
jstl-1.2.jar
log4j-1.2.17.jar
mysql-connector-java-8.0.11.jar
ognl-3.0.6.jar
ojdbc6.jar
pager-taglib.jar
poi-3.9-20121203.jar
poi-examples-3.9-20121203.jar
poi-excelant-3.9-20121203.jar
poi-ooxml-3.9-20121203.jar
poi-ooxml-schemas-3.9-20121203.jar
poi-scratchpad-3.9-20121203.jar
servlet-api.jar
shiro-core-1.2.3.jar
shiro-ehcache-1.2.3.jar
shiro-spring-1.2.3.jar
shiro-web-1.2.3.jar
spring-aop-4.0.0.RELEASE.jar
spring-aspects-4.0.0.RELEASE.jar
spring-beans-4.0.0.RELEASE.jar
spring-context-4.0.0.RELEASE.jar
spring-core-4.0.0.RELEASE.jar
spring-expression-4.0.0.RELEASE.jar
spring-jdbc-4.0.0.RELEASE.jar
spring-orm-4.0.0.RELEASE.jar
spring-tx-4.0.0.RELEASE.jar
spring-web-4.0.0.RELEASE.jar
spring-webmvc-4.0.0.RELEASE.jar
standard-1.1.2.jar
struts2-core-2.3.15.3.jar
struts2-spring-plugin-2.3.15.3.jar
ueditor-1.1.1.1.jar
xwork-core-2.3.15.3.jar
~~~

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
