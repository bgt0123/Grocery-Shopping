package com.master.groceryshopping.application.mapper;

import com.master.groceryshopping.application.dto.ItemDto;
import com.master.groceryshopping.application.dto.ShoppingListDto;
import com.master.groceryshopping.domain.model.ShoppingList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper for transforming ShoppingList domain model to ShoppingListDto.
 * Responsible for Domain → DTO transformation for API layer.
 */
@Component
@RequiredArgsConstructor
public class ShoppingListDtoMapper {

    private final ItemDtoMapper itemDtoMapper;

    public ShoppingListDto.ShoppingListResponse toResponse(ShoppingList shoppingList) {
        if (shoppingList == null) {
            return null;
        }

        List<ItemDto> itemDtos = itemDtoMapper.toDtoList(shoppingList.getItems());

        return new ShoppingListDto.ShoppingListResponse(
                shoppingList.getId(),
                shoppingList.getOwnerId(),
                shoppingList.getName(),
                itemDtos
        );
    }

    public List<ShoppingListDto.ShoppingListResponse> toResponseList(List<ShoppingList> shoppingLists) {
        if (shoppingLists == null) {
            return List.of();
        }
        return shoppingLists.stream()
                .map(this::toResponse)
                .toList();
    }
}