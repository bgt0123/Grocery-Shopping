package com.master.groceryshopping.infrastructure.persistence;

import com.master.groceryshopping.infrastructure.persistence.entity.ShoppingListEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataShoppingListRepository
        extends JpaRepository<ShoppingListEntity, UUID> {

    List<ShoppingListEntity> findByOwnerId(UUID ownerId);
}
