package com.example;

import io.micronaut.runtime.server.EmbeddedServer;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@MicronautTest
public class ItemControllerTest {

    @Inject
    EmbeddedServer server;

    private String baseUrl() {
        return "http://localhost:" + server.getPort();
    }

    @Test
    void testRootEndpoint() {
        given()
            .baseUri(baseUrl())
        .when()
            .get("/")
        .then()
            .statusCode(200)
            .body("ok", equalTo(true))
            .body("service", equalTo("micronaut-java-microservice-boilerplate"));
    }

    @Test
    void testHealthEndpoint() {
        given()
            .baseUri(baseUrl())
        .when()
            .get("/health")
        .then()
            .statusCode(200)
            .body("ok", equalTo(true))
            .body("status", equalTo("healthy"));
    }

    @Test
    void testCreateAndGetItem() {
        String id = given()
            .baseUri(baseUrl())
            .contentType("application/json")
            .body("{\"name\":\"Test Item\",\"description\":\"A test item\",\"price\":9.99}")
        .when()
            .post("/api/v1/items")
        .then()
            .statusCode(201)
            .body("ok", equalTo(true))
            .body("data.item.name", equalTo("Test Item"))
            .extract()
            .path("data.item.id");

        given()
            .baseUri(baseUrl())
        .when()
            .get("/api/v1/items/" + id)
        .then()
            .statusCode(200)
            .body("ok", equalTo(true))
            .body("data.item.name", equalTo("Test Item"));
    }

    @Test
    void testListItems() {
        given()
            .baseUri(baseUrl())
        .when()
            .get("/api/v1/items")
        .then()
            .statusCode(200)
            .body("ok", equalTo(true))
            .body("data.items", isA(java.util.List.class));
    }

    @Test
    void testUpdateItem() {
        String id = given()
            .baseUri(baseUrl())
            .contentType("application/json")
            .body("{\"name\":\"Update Me\",\"description\":\"Before update\",\"price\":5.00}")
        .when()
            .post("/api/v1/items")
        .then()
            .statusCode(201)
            .extract()
            .path("data.item.id");

        given()
            .baseUri(baseUrl())
            .contentType("application/json")
            .body("{\"name\":\"Updated Item\"}")
        .when()
            .patch("/api/v1/items/" + id)
        .then()
            .statusCode(200)
            .body("ok", equalTo(true))
            .body("data.item.name", equalTo("Updated Item"));
    }

    @Test
    void testDeleteItem() {
        String id = given()
            .baseUri(baseUrl())
            .contentType("application/json")
            .body("{\"name\":\"Delete Me\",\"description\":\"To be deleted\",\"price\":1.00}")
        .when()
            .post("/api/v1/items")
        .then()
            .statusCode(201)
            .extract()
            .path("data.item.id");

        given()
            .baseUri(baseUrl())
        .when()
            .delete("/api/v1/items/" + id)
        .then()
            .statusCode(204);

        given()
            .baseUri(baseUrl())
        .when()
            .get("/api/v1/items/" + id)
        .then()
            .statusCode(404);
    }

    @Test
    void testGetItemNotFound() {
        given()
            .baseUri(baseUrl())
        .when()
            .get("/api/v1/items/00000000-0000-0000-0000-000000000000")
        .then()
            .statusCode(404);
    }
}
