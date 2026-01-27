package com.master.groceryshopping.domain.repository;

import com.master.groceryshopping.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for User aggregate root.
 * This is part of the domain layer and defines the contract for persistence.
 */
public interface UserRepository {
    
    User save(User user);
    
    Optional<User> findById(UUID id);
    
    List<User> findAll();
    
    void deleteById(UUID id);
    
    boolean existsById(UUID id);
}
