/*
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 *
 * Copyright 2020-2026 the original author or authors.
 */

package org.quickperf.sql.config;

import org.h2.jdbcx.JdbcDataSource;

import javax.sql.DataSource;
import java.util.concurrent.ThreadLocalRandom;

public class TestDataSourceBuilder {

    private TestDataSourceBuilder() { }

    public static TestDataSourceBuilder aDataSource() {
        return new TestDataSourceBuilder();
    }

    public DataSource build() {
        int randomInt = Math.abs(ThreadLocalRandom.current().nextInt());
        // DB_CLOSE_DELAY=-1 keeps the in-memory database when Hibernate closes its connections
        String url = "jdbc:h2:mem:test" + randomInt + ";DB_CLOSE_DELAY=-1";
        JdbcDataSource dataSource = new JdbcDataSource();
        dataSource.setURL(url);
        dataSource.setUser("qp");
        dataSource.setPassword("");
        return dataSource;
    }

}
