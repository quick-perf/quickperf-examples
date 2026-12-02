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

import football.entity.Player;
import football.entity.Team;
import jakarta.persistence.EntityManager;
import org.hibernate.cfg.JdbcSettings;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import org.hibernate.tool.schema.Action;

import javax.sql.DataSource;

public class HibernateEntityManagerBuilder {

    private HibernateEntityManagerBuilder() {}

    public static EntityManager anHibernateEntityManager(DataSource dataSource) {
        return new HibernatePersistenceConfiguration("football")
                .managedClass(Player.class)
                .managedClass(Team.class)
                // Hibernate gets its connections from this DataSource
                .property(JdbcSettings.DATASOURCE, dataSource)
                .property("hibernate.jdbc.batch_size", 25)
                // Creates the tables, then executes the import.sql script
                .schemaToolingAction(Action.CREATE)
                .createEntityManagerFactory()
                .createEntityManager();
    }

}
