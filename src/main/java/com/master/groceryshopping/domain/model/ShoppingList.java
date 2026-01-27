package com.master.groceryshopping.domain.model;

import com.master.groceryshopping.domain.exception.DomainException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * ShoppingList domain entity representing a user's shopping list.
 */
@Getter
public class ShoppingList {
    
    private final UUID id;
    private final UUID ownerId;
    private String name;
    private final List<Item> items;
    private Note note;

    // Constructor for creating new shopping list
    public ShoppingList(UUID ownerId, String name) {
        this.id = UUID.randomUUID();
        this.ownerId = ownerId;
        this.items = new ArrayList<>();
        setName(name);
    }

    // Constructor for reconstituting from persistence
    public ShoppingList(UUID id, UUID ownerId, String name, List<Item> items, Note note) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.items = items != null ? new ArrayList<>(items) : new ArrayList<>();
        this.note = note;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new DomainException("Shopping list name cannot be empty");
        }
        if (name.length() > 100) {
            throw new DomainException("Shopping list name cannot exceed 100 characters");
        }
        this.name = name.trim();
    }

    public void addItem(Item item) {
        if (item == null) {
            throw new DomainException("Item cannot be null");
        }
        this.items.add(item);
    }

    public void removeItem(UUID itemId) {
        this.items.removeIf(item -> item.getId().equals(itemId));
    }

    public void updateItem(UUID itemId, String newName, int newQuantity) {
        Item item = items.stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new DomainException("Item not found in shopping list"));
        
        item.setName(newName);
        item.setQuantity(newQuantity);
    }

    public void setNote(Note note) {
        this.note = note;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int getTotalItemCount() {
        return items.stream()
                .mapToInt(Item::getQuantity)
                .sum();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShoppingList that = (ShoppingList) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
