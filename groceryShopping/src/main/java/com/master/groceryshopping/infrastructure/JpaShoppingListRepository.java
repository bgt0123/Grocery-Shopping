package com.master.groceryshopping.infrastructure;

import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.domain.repository.ShoppingListRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
class JpaShoppingListRepository implements ShoppingListRepository {

    private final SpringDataShoppingListRepository jpaRepo;
    private final ShoppingListMapper mapper;

    @Override
    public ShoppingList save(ShoppingList shoppingList) {
        var entity = mapper.toEntity(shoppingList);
        return mapper.toDomain(jpaRepo.save(entity));
    }

    @Override
    public Optional<ShoppingList> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<ShoppingList> findByOwnerId(UUID ownerId) {
        return null;
    }

    @Override
    public void deleteById(UUID id) {

    }
}