package com.example;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

import java.util.List;
import java.util.Map;

@Controller("/")
public class RootController {

    @Get
    public Map<String, Object> root() {
        return Map.of(
                "ok", true,
                "service", "micronaut-java-microservice-boilerplate",
                "version", "0.1.0",
                "endpoints", List.of(
                        "GET /health",
                        "GET /api/v1/items",
                        "POST /api/v1/items",
                        "GET /api/v1/items/{id}",
                        "PATCH /api/v1/items/{id}",
                        "DELETE /api/v1/items/{id}"
                )
        );
    }
}
