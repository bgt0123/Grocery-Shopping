package com.master.groceryshopping.application.mapper;

import com.master.groceryshopping.application.dto.user.UserDto;
import com.master.groceryshopping.domain.model.User;

public class UserMapper {

    private UserMapper() {}

    public static UserDto toDto(User user) {
        return new UserDto(
                user.getId(),
                user.getName()
        );
    }
}