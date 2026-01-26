package com.master.groceryshopping.domain.model;


import com.master.groceryshopping.domain.exception.InvalidItemQuantityException;

import java.util.Objects;
import java.util.UUID;

public class Item {

    private final UUID id;
    private final String name;
    private int quantity;

    public Item(UUID id, String name, int quantity) throws InvalidItemQuantityException {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        changeQuantity(quantity);
    }

    public void changeQuantity(int newQuantity) throws InvalidItemQuantityException {
        if (newQuantity < 1) {
            throw new InvalidItemQuantityException(newQuantity);
        }
        this.quantity = newQuantity;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
}