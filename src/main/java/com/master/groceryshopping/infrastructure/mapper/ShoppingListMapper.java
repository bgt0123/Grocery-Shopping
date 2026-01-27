package com.master.groceryshopping.infrastructure.mapper;

import com.master.groceryshopping.domain.model.Item;
import com.master.groceryshopping.domain.model.Note;
import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.infrastructure.persistence.jpa.entity.ItemEntity;
import com.master.groceryshopping.infrastructure.persistence.jpa.entity.ShoppingListEntity;
import com.master.groceryshopping.infrastructure.persistence.jpa.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Manual mapper for ShoppingList domain model and ShoppingListEntity.
 */
@Component
public class ShoppingListMapper {

    public ShoppingListEntity toEntity(ShoppingList shoppingList, UserEntity owner) {
        if (shoppingList == null) {
            return null;
        }
        
        ShoppingListEntity entity = new ShoppingListEntity();
        entity.setId(shoppingList.getId());
        entity.setOwner(owner);
        entity.setName(shoppingList.getName());
        entity.setItems(itemsToEntities(shoppingList.getItems()));
        entity.setNoteText(shoppingList.getNote() != null ? shoppingList.getNote().text() : null);
        
        return entity;
    }

    public ShoppingList toDomain(ShoppingListEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Note note = (entity.getNoteText() != null && !entity.getNoteText().trim().isEmpty()) 
            ? new Note(entity.getNoteText()) 
            : null;
        
        return new ShoppingList(
            entity.getId(),
            entity.getOwner().getId(),
            entity.getName(),
            itemsToDomain(entity.getItems()),
            note
        );
    }

    public ItemEntity itemToEntity(Item item) {
        if (item == null) {
            return null;
        }
        
        ItemEntity entity = new ItemEntity();
        entity.setId(item.getId());
        entity.setName(item.getName());
        entity.setQuantity(item.getQuantity());
        
        return entity;
    }

    public Item itemToDomain(ItemEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new Item(
            entity.getId(),
            entity.getName(),
            entity.getQuantity()
        );
    }

    public List<ItemEntity> itemsToEntities(List<Item> items) {
        if (items == null) {
            return new ArrayList<>();
        }
        
        return items.stream()
            .map(this::itemToEntity)
            .toList();
    }

    public List<Item> itemsToDomain(List<ItemEntity> entities) {
        if (entities == null) {
            return new ArrayList<>();
        }
        
        return entities.stream()
            .map(this::itemToDomain)
            .toList();
    }
}
