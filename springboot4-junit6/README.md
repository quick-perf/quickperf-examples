This **Spring Boot 4 project** illustrates how to use **QuickPerf** with **JUnit 6** during testing of a *repository*, a *service* or a *controller*.<br><br>

It needs Java 17 or later. The `quick-perf-sql-spring-boot-starter` dependency, for Spring Boot 3 and 4, proxies the `DataSource` of the application, and the one of the `@DataJpaTest` tests. See the [Spring page](https://github.com/quick-perf/doc/wiki/Spring) of the QuickPerf documentation.

`quick-perf-junit6` executes the QuickPerf annotations. The [junit-platform.properties](src/test/resources/junit-platform.properties) file enables the autodetection of the JUnit extensions, so that JUnit registers the QuickPerf extension for every test. See the [JUnit 6 page](https://github.com/quick-perf/doc/wiki/JUnit-6) of the QuickPerf documentation.

The test classes execute the [import-teams.sql](src/test/resources/import-teams.sql) and [import-players.sql](src/test/resources/import-players.sql) scripts with the `spring.sql.init.data-locations` property.
These scripts insert two teams and two players in the database.

Global annotations are configured in [QuickPerfConfiguration](src/test/java/org/quickperf/QuickPerfConfiguration.java). These annotations apply on each test.
