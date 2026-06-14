package com.truong.auth_service.configuration;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserSequenceSyncRunner implements ApplicationRunner {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(ApplicationArguments args) {
        try {
            syncUserSequence();
        } catch (Exception ex) {
            log.warn("Failed to sync users sequence on startup: {}", ex.getMessage());
        }
    }

    private void syncUserSequence() {
        Long maxId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) FROM users", Long.class);
        if (maxId == null) {
            maxId = 0L;
        }

        String sequenceName = jdbcTemplate.queryForObject(
                "SELECT pg_get_serial_sequence('users', 'id')",
                String.class
        );

        if (sequenceName == null || sequenceName.isBlank()) {
            log.warn("No serial sequence found for users.id; skip sync");
            return;
        }

        Long syncedValue = jdbcTemplate.queryForObject(
                "SELECT setval(?::regclass, ?, false)",
                Long.class,
                sequenceName,
                maxId + 1
        );

        log.info("Users sequence synced to {}", syncedValue);
    }
}
