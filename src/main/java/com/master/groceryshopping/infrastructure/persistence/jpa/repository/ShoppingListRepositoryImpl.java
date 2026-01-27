package com.master.groceryshopping.infrastructure.persistence.jpa.repository;

import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.domain.repository.ShoppingListRepository;
import com.master.groceryshopping.infrastructure.mapper.ShoppingListMapper;
import com.master.groceryshopping.infrastructure.persistence.jpa.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Implementation of ShoppingListRepository using JPA.
 */
@Component
@RequiredArgsConstructor
public class ShoppingListRepositoryImpl implements ShoppingListRepository {

    private final JpaShoppingListRepository jpaShoppingListRepository;
    private final ShoppingListMapper shoppingListMapper;
    private final JpaUserRepository jpaUserRepository;
    @Override
    public ShoppingList save(ShoppingList shoppingList) {
        UserEntity owner = jpaUserRepository.findById(shoppingList.getOwnerId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        var entity = shoppingListMapper.toEntity(shoppingList, owner);
        var savedEntity = jpaShoppingListRepository.save(entity);
        return shoppingListMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<ShoppingList> findById(UUID id) {
        return jpaShoppingListRepository.findById(id)
                .map(shoppingListMapper::toDomain);
    }

    @Override
    public List<ShoppingList> findByOwnerId(UUID ownerId) {
        return jpaShoppingListRepository.findByOwnerId(ownerId).stream()
                .map(shoppingListMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        jpaShoppingListRepository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaShoppingListRepository.existsById(id);
    }
}
