package com.master.groceryshopping.domain.model;

import com.master.groceryshopping.domain.exception.DomainException;
import lombok.Getter;

import java.util.UUID;

/**
 * Item domain entity representing a product in a shopping list.
 */
@Getter
public class Item {
    
    private final UUID id;
    private String name;
    private int quantity;

    // Constructor for creating new item
    public Item(String name, int quantity) {
        this.id = UUID.randomUUID();
        setName(name);
        setQuantity(quantity);
    }

    // Constructor for reconstituting from persistence
    public Item(UUID id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new DomainException("Item name cannot be empty");
        }
        if (name.length() > 100) {
            throw new DomainException("Item name cannot exceed 100 characters");
        }
        this.name = name.trim();
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new DomainException("Item quantity must be at least 1");
        }
        if (quantity > 999) {
            throw new DomainException("Item quantity cannot exceed 999");
        }
        this.quantity = quantity;
    }

    public void increaseQuantity(int amount) {
        if (amount < 1) {
            throw new DomainException("Amount must be positive");
        }
        setQuantity(this.quantity + amount);
    }

    public void decreaseQuantity(int amount) {
        if (amount < 1) {
            throw new DomainException("Amount must be positive");
        }
        setQuantity(this.quantity - amount);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return id.equals(item.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
