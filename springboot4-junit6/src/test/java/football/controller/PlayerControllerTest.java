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

package football.controller;

import football.FootballApplication;
import football.dto.PlayerWithTeamName;
import org.junit.jupiter.api.Test;
import org.quickperf.sql.annotation.ExpectSelect;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
  classes = {FootballApplication.class}
, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
, properties = "spring.sql.init.data-locations=classpath:import-teams.sql"
                                   + ",classpath:import-players.sql"
)
public class PlayerControllerTest {

    @LocalServerPort
    private int port;

    // The SELECT statements are executed by a thread of the web server: QuickPerf records them for the test
    private final RestClient restClient = RestClient.create();

    @ExpectSelect(1)
    @Test
    public void should_get_all_players() {

        // GIVEN
        String url = "http://localhost:" + port + "/players";

        // WHEN
        ResponseEntity<List<PlayerWithTeamName>> playersResponseEntity = restClient
                .get().uri(url)
                .retrieve()
                .toEntity(new ParameterizedTypeReference<>() {});

        // THEN
        assertThat(playersResponseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);

        List<PlayerWithTeamName> players = playersResponseEntity.getBody();
        assertThat(players).hasSize(2);

    }

}
