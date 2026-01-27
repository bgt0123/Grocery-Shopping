package com.master.groceryshopping.domain.exception;

import java.util.UUID;

/**
 * Exception thrown when a shopping list is not found.
 */
public class ShoppingListNotFoundException extends DomainException {
    
    public ShoppingListNotFoundException(UUID shoppingListId) {
        super("Shopping list with ID " + shoppingListId + " not found");
    }
}
