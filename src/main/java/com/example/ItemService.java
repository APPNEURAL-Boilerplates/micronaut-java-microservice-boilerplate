package com.example;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.UUID;

@Singleton
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public List<Item> list() {
        return repository.list();
    }

    public Item get(UUID id) {
        return repository.get(id).orElseThrow(() -> new HttpStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    public Item create(Item item) {
        if (item.getId() == null) {
            item.setId(UUID.randomUUID());
        }
        item.setCreatedAt(java.time.Instant.now());
        item.setUpdatedAt(java.time.Instant.now());
        return repository.create(item);
    }

    public Item update(UUID id, Item update) {
        Item existing = get(id);
        if (update.getName() != null) {
            existing.setName(update.getName());
        }
        if (update.getDescription() != null) {
            existing.setDescription(update.getDescription());
        }
        if (update.getPrice() != null) {
            existing.setPrice(update.getPrice());
        }
        return repository.update(existing);
    }

    public void delete(UUID id) {
        get(id);
        repository.delete(id);
    }
}
