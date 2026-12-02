This **Spring Boot project** illustrates how to use **QuickPerf** with **JUnit 4** during testing of a *repository*, a *service* or a *controller*.<br><br>

At the beginning of each test, a SQL script defined in the [import.sql](src/test/resources/import.sql) file is executed.
This script inserts two players and their team in the database.

Global annotations are configured in [QuickPerfConfiguration](src/test/java/org/quickperf/QuickPerfConfiguration.java). These annotations apply on each test.

For QuickPerf to be able to spy on your SQL requests, it needs to proxy your DataSource with [datasource-proxy](https://github.com/ttddyy/datasource-proxy).
In this example, the `org.quickperf:quick-perf-springboot2-sql-starter` dependency does it: its auto-configuration registers 
the `QuickPerfProxyBeanPostProcessor` bean post processor (from `org.quickperf:quick-perf-sql-spring5`) that proxies your DataSource.
