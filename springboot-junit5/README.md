This **Spring Boot project** illustrates how to use **QuickPerf** with **JUnit 5** during testing of a *repository*, a *service* or a *controller*.<br><br>

The test classes execute the [import-teams.sql](src/test/resources/import-teams.sql) and [import-players.sql](src/test/resources/import-players.sql) scripts with the `spring.datasource.data` property.
These scripts insert two teams and two players in the database.

Global annotations are configured in [QuickPerfConfiguration](src/test/java/org/quickperf/QuickPerfConfiguration.java). These annotations apply on each test.