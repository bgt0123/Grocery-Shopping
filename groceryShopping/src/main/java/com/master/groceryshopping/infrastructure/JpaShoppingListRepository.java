package com.master.groceryshopping.infrastructure;

import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.domain.repository.ShoppingListRepository;
import com.master.groceryshopping.infrastructure.persistence.SpringDataShoppingListRepository;
import com.master.groceryshopping.infrastructure.persistence.mapper.ShoppingListEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
class JpaShoppingListRepository implements ShoppingListRepository {

    private final SpringDataShoppingListRepository jpaRepo;

    JpaShoppingListRepository(SpringDataShoppingListRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public ShoppingList save(ShoppingList shoppingList) {
        var entity = ShoppingListEntityMapper.toEntity(shoppingList);
        var saved = jpaRepo.save(entity);
        return ShoppingListEntityMapper.toDomain(saved);
    }

    @Override
    public Optional<ShoppingList> findById(UUID id) {
        return jpaRepo.findById(id)
                .map(ShoppingListEntityMapper::toDomain);
    }

    @Override
    public List<ShoppingList> findByOwnerId(UUID ownerId) {
        return jpaRepo.findByOwnerId(ownerId)
                .stream()
                .map(ShoppingListEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepo.deleteById(id);
    }
}