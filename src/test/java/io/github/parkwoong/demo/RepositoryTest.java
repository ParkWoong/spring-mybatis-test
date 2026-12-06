package io.github.parkwoong.demo;

import static org.junit.jupiter.api.Assertions.*;

import io.github.parkwoong.demo.infra.entity.RequestLog;
import io.github.parkwoong.demo.infra.repository.ApiRequestLogRepository;
import io.github.parkwoong.demo.infra.repository.ClientBackendApiRepository;

import lombok.RequiredArgsConstructor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestConstructor;

@SpringBootTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@RequiredArgsConstructor
class RepositoryTest {
    private final ApiRequestLogRepository logs;
    private final ClientBackendApiRepository routes;
    private final JdbcTemplate jdbc;

    @Test
    void originalInsertAndSelect() {
        assertEquals(0, logs.saveRequestHistory(null));
        RequestLog entry =
                RequestLog.builder()
                        .userId("sample' --")
                        .requestUri("/sample")
                        .responseCode("200")
                        .build();
        assertEquals(1, logs.saveRequestHistory(entry));
        assertEquals(
                "sample' --",
                jdbc.queryForObject("select user_id from api_request_log", String.class));
        assertEquals(17, entry.getTYmdhms().length());
        assertEquals(
                "http://localhost:9090", routes.getClientBackendApis().get(0).get("backend_api"));
    }
}
