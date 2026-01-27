package com.master.groceryshopping.application.usecase;

import com.master.groceryshopping.application.dto.ItemDto;
import com.master.groceryshopping.application.dto.ShoppingListDto;
import com.master.groceryshopping.domain.exception.ItemNotFoundException;
import com.master.groceryshopping.domain.exception.ShoppingListNotFoundException;
import com.master.groceryshopping.domain.exception.UserNotFoundException;
import com.master.groceryshopping.domain.model.Item;
import com.master.groceryshopping.domain.model.ShoppingList;
import com.master.groceryshopping.domain.repository.ShoppingListRepository;
import com.master.groceryshopping.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Application service for shopping list use cases.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class ShoppingListService {

    private final ShoppingListRepository shoppingListRepository;
    private final UserRepository userRepository;

    public ShoppingListDto.ShoppingListResponse createShoppingList(
            UUID userId, 
            ShoppingListDto.CreateShoppingListRequest request) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }
        
        ShoppingList shoppingList = new ShoppingList(userId, request.name());
        ShoppingList savedList = shoppingListRepository.save(shoppingList);
        return mapToResponse(savedList);
    }

    @Transactional(readOnly = true)
    public ShoppingListDto.ShoppingListResponse getShoppingListById(UUID shoppingListId) {
        ShoppingList shoppingList = shoppingListRepository.findById(shoppingListId)
                .orElseThrow(() -> new ShoppingListNotFoundException(shoppingListId));
        return mapToResponse(shoppingList);
    }

    @Transactional(readOnly = true)
    public List<ShoppingListDto.ShoppingListResponse> getShoppingListsForUser(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }
        
        return shoppingListRepository.findByOwnerId(userId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ShoppingListDto.ShoppingListResponse updateShoppingList(
            UUID shoppingListId,
            ShoppingListDto.UpdateShoppingListRequest request) {
        ShoppingList shoppingList = shoppingListRepository.findById(shoppingListId)
                .orElseThrow(() -> new ShoppingListNotFoundException(shoppingListId));
        
        shoppingList.setName(request.name());
        ShoppingList updatedList = shoppingListRepository.save(shoppingList);
        return mapToResponse(updatedList);
    }

    public void deleteShoppingList(UUID shoppingListId) {
        if (!shoppingListRepository.existsById(shoppingListId)) {
            throw new ShoppingListNotFoundException(shoppingListId);
        }
        shoppingListRepository.deleteById(shoppingListId);
    }

    public ItemDto addItem(UUID shoppingListId, ItemDto.CreateItemRequest request) {
        ShoppingList shoppingList = shoppingListRepository.findById(shoppingListId)
                .orElseThrow(() -> new ShoppingListNotFoundException(shoppingListId));
        
        Item item = new Item(request.name(), request.quantity());
        shoppingList.addItem(item);
        shoppingListRepository.save(shoppingList);
        
        return new ItemDto(item.getId(), item.getName(), item.getQuantity());
    }

    @Transactional(readOnly = true)
    public List<ItemDto> getItems(UUID shoppingListId) {
        ShoppingList shoppingList = shoppingListRepository.findById(shoppingListId)
                .orElseThrow(() -> new ShoppingListNotFoundException(shoppingListId));
        
        return shoppingList.getItems().stream()
                .map(item -> new ItemDto(item.getId(), item.getName(), item.getQuantity()))
                .toList();
    }

    public ItemDto updateItem(
            UUID shoppingListId,
            UUID itemId,
            ItemDto.UpdateItemRequest request) {
        ShoppingList shoppingList = shoppingListRepository.findById(shoppingListId)
                .orElseThrow(() -> new ShoppingListNotFoundException(shoppingListId));
        
        shoppingList.updateItem(itemId, request.name(), request.quantity());
        shoppingListRepository.save(shoppingList);
        
        Item updatedItem = shoppingList.getItems().stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new ItemNotFoundException(itemId));
        
        return new ItemDto(updatedItem.getId(), updatedItem.getName(), updatedItem.getQuantity());
    }

    public void deleteItem(UUID shoppingListId, UUID itemId) {
        ShoppingList shoppingList = shoppingListRepository.findById(shoppingListId)
                .orElseThrow(() -> new ShoppingListNotFoundException(shoppingListId));
        
        shoppingList.removeItem(itemId);
        shoppingListRepository.save(shoppingList);
    }

    private ShoppingListDto.ShoppingListResponse mapToResponse(ShoppingList shoppingList) {
        List<ItemDto> items = shoppingList.getItems().stream()
                .map(item -> new ItemDto(item.getId(), item.getName(), item.getQuantity()))
                .toList();
        
        return new ShoppingListDto.ShoppingListResponse(
                shoppingList.getId(),
                shoppingList.getOwnerId(),
                shoppingList.getName(),
                items
        );
    }
}
