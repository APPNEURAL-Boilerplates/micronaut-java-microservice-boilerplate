package com.example;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Controller("/api/v1/items")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @Get
    public Map<String, Object> list() {
        List<Item> items = service.list();
        return Map.of("ok", true, "data", Map.of("items", items));
    }

    @Post
    public HttpResponse<Map<String, Object>> create(@Body Item item) {
        Item created = service.create(item);
        return HttpResponse.created(Map.of("ok", true, "data", Map.of("item", created)));
    }

    @Get("/{id}")
    public Map<String, Object> get(UUID id) {
        Item item = service.get(id);
        return Map.of("ok", true, "data", Map.of("item", item));
    }

    @Patch("/{id}")
    public Map<String, Object> update(UUID id, @Body Item item) {
        Item updated = service.update(id, item);
        return Map.of("ok", true, "data", Map.of("item", updated));
    }

    @Delete("/{id}")
    public HttpResponse<Void> delete(UUID id) {
        service.delete(id);
        return HttpResponse.noContent();
    }
}
