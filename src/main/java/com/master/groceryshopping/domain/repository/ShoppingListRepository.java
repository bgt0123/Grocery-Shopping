package com.master.groceryshopping.domain.repository;

import com.master.groceryshopping.domain.model.ShoppingList;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for ShoppingList aggregate root.
 */
public interface ShoppingListRepository {
    
    ShoppingList save(ShoppingList shoppingList);
    
    Optional<ShoppingList> findById(UUID id);
    
    List<ShoppingList> findByOwnerId(UUID ownerId);
    
    void deleteById(UUID id);
    
    boolean existsById(UUID id);
}
