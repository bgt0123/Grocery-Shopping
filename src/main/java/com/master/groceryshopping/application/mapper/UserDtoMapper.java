package com.master.groceryshopping.application.mapper;

import com.master.groceryshopping.application.dto.UserDto;
import com.master.groceryshopping.domain.model.User;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper for transforming User domain model to UserDto.
 * Responsible for Domain → DTO transformation for API layer.
 */

@Component
public class UserDtoMapper {

    public UserDto toDto(User user) {
        if (user == null) {
            return null;
        }
        return new UserDto(user.getId(), user.getName());
    }


    public List<UserDto> toDtoList(List<User> users) {
        if (users == null) {
            return List.of();
        }
        return users.stream()
                .map(this::toDto)
                .toList();
    }
}