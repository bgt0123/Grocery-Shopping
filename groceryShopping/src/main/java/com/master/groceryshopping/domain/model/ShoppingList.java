package com.master.groceryshopping.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ShoppingList {

    private final UUID id;
    private final UUID ownerId;
    private final String name;
    private final List<Item> items = new ArrayList<>();

    public ShoppingList(UUID id, UUID ownerId, String name) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
    }

    public void addItem(Item item) {
        items.add(item);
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
        return items;
    }
}