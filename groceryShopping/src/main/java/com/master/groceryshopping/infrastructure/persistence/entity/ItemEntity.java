package com.master.groceryshopping.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "items")
public class ItemEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shopping_list_id", nullable = false)
    private ShoppingListEntity shoppingList;

    protected ItemEntity() {
        // JPA
    }

    public ItemEntity(UUID id, String name, int quantity, ShoppingListEntity shoppingList) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.shoppingList = shoppingList;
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

    public ShoppingListEntity getShoppingList() {
        return shoppingList;
    }
}