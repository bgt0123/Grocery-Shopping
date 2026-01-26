package com.master.groceryshopping.infrastructure.persistence.mapper;

import com.master.groceryshopping.domain.model.Item;
import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.infrastructure.persistence.entity.ItemEntity;
import com.master.groceryshopping.infrastructure.persistence.entity.ShoppingListEntity;

import java.util.stream.Collectors;

public class ShoppingListEntityMapper {

    private ShoppingListEntityMapper() {}

    // Domain -> JPA
    public static ShoppingListEntity toEntity(ShoppingList domain) {
        ShoppingListEntity entity =
                new ShoppingListEntity(
                        domain.getId(),
                        domain.getOwnerId(),
                        domain.getName()
                );

        domain.getItems().forEach(item ->
                entity.getItems().add(toItemEntity(item, entity))
        );

        return entity;
    }

    // JPA -> Domain
    public static ShoppingList toDomain(ShoppingListEntity entity) {
        ShoppingList domain =
                new ShoppingList(
                        entity.getId(),
                        entity.getOwnerId(),
                        entity.getName()
                );

        entity.getItems().forEach(item ->
                domain.addItem(
                        new Item(
                                item.getId(),
                                item.getName(),
                                item.getQuantity()
                        )
                )
        );

        return domain;
    }

    private static ItemEntity toItemEntity(Item item, ShoppingListEntity owner) {
        return new ItemEntity(
                item.getId(),
                item.getName(),
                item.getQuantity(),
                owner
        );
    }
}
