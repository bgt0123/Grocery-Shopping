package com.master.groceryshopping.domain.model;

import java.util.Objects;
import java.util.UUID;

public class User {

    private final UUID id;
    private final String name;

    public User(UUID id, String name) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}