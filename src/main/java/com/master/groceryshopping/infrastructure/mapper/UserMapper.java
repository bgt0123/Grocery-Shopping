package com.master.groceryshopping.infrastructure.mapper;

import com.master.groceryshopping.domain.model.User;
import com.master.groceryshopping.infrastructure.persistence.jpa.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

/**
 * Manual mapper for User domain model and UserEntity.
 */
@Component
public class UserMapper {

    public UserEntity toEntity(User user) {
        if (user == null) {
            return null;
        }
        
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setShoppingLists(new ArrayList<>());
        
        return entity;
    }

    public User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new User(
            entity.getId(),
            entity.getName(),
            new ArrayList<>()
        );
    }
}
