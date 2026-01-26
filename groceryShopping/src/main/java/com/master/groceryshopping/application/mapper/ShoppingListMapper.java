package com.master.groceryshopping.application.mapper;

import com.master.groceryshopping.application.dto.shoppinglist.ShoppingListDto;
import com.master.groceryshopping.domain.model.ShoppingList;

import java.util.stream.Collectors;

public class ShoppingListMapper {


    public static ShoppingListDto toDto(ShoppingList list) {
        return new ShoppingListDto(
                list.getId(),
                list.getOwnerId(),
                list.getName(),
                list.getItems()
                        .stream()
                        .map(ItemMapper::toDto)
                        .collect(Collectors.toList())
        );
    }
}