package com.master.groceryshopping.domain.model;

import com.master.groceryshopping.domain.exception.DomainException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * User domain entity representing a user in the system.
 * This is a rich domain model with business logic.
 */
@Getter
public class User {
    
    private final UUID id;
    private String name;
    private final List<ShoppingList> shoppingLists;

    // Constructor for creating new user
    public User(String name) {
        this.id = UUID.randomUUID();
        this.shoppingLists = new ArrayList<>();
        setName(name);
    }

    // Constructor for reconstituting from persistence
    public User(UUID id, String name, List<ShoppingList> shoppingLists) {
        this.id = id;
        this.name = name;
        this.shoppingLists = shoppingLists != null ? new ArrayList<>(shoppingLists) : new ArrayList<>();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new DomainException("User name cannot be empty");
        }
        if (name.length() > 100) {
            throw new DomainException("User name cannot exceed 100 characters");
        }
        this.name = name.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id.equals(user.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
