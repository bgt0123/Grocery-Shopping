package com.master.groceryshopping.infrastructure.persistence.jpa.repository;

import com.master.groceryshopping.infrastructure.persistence.jpa.entity.ShoppingListEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Spring Data JPA repository for ShoppingListEntity.
 */
@Repository
public interface JpaShoppingListRepository extends JpaRepository<ShoppingListEntity, UUID> {
    
    List<ShoppingListEntity> findByOwnerId(UUID ownerId);
}
