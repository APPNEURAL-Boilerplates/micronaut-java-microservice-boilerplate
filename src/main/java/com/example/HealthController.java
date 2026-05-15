package com.example;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

import java.time.Instant;
import java.util.Map;

@Controller("/health")
public class HealthController {

    private final Instant startedAt = Instant.now();

    @Get
    public Map<String, Object> health() {
        return Map.of(
                "ok", true,
                "status", "healthy",
                "uptime_seconds", java.time.Duration.between(startedAt, Instant.now()).getSeconds()
        );
    }
}
