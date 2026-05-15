package com.example;

import jakarta.inject.Singleton;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
public class ItemRepository {
    private final Map<UUID, Item> items = new ConcurrentHashMap<>();

    public List<Item> list() {
        return new ArrayList<>(items.values());
    }

    public Optional<Item> get(UUID id) {
        return Optional.ofNullable(items.get(id));
    }

    public Item create(Item item) {
        items.put(item.getId(), item);
        return item;
    }

    public Item update(Item item) {
        item.setUpdatedAt(Instant.now());
        items.put(item.getId(), item);
        return item;
    }

    public void delete(UUID id) {
        items.remove(id);
    }
}
