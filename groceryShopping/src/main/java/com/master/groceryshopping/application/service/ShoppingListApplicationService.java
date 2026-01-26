package com.master.groceryshopping.application.service;

import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.domain.repository.ShoppingListRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ShoppingListApplicationService {

    private final ShoppingListRepository repository;

    public ShoppingListApplicationService(ShoppingListRepository repository) {
        this.repository = repository;
    }

    public ShoppingList create(UUID userId, String name) {
        ShoppingList list = new ShoppingList(
                UUID.randomUUID(),
                userId,
                name
        );
        return repository.save(list);
    }

    public List<ShoppingList> getAllForUser(UUID userId) {
        return repository.findByOwnerId(userId);
    }
}
