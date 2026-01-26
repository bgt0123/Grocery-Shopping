package com.master.groceryshopping.domain.model;

import java.util.*;

public class ShoppingList {

    private final UUID id;
    private final UUID ownerId;
    private String name;
    private final List<Item> items = new ArrayList<>();

    public ShoppingList(UUID id, UUID ownerId, String name) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.ownerId = Objects.requireNonNull(ownerId, "ownerId must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    public void rename(String newName) {
        this.name = Objects.requireNonNull(newName, "name must not be null");
    }

    public void addItem(Item item) {
        Objects.requireNonNull(item, "item must not be null");
        items.add(item);
    }

    public void removeItem(UUID itemId) {
        items.removeIf(item -> item.getId().equals(itemId));
    }

    public Optional<Item> findItem(UUID itemId) {
        return items.stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst();
    }

    public UUID getId() {
        return id;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }
}