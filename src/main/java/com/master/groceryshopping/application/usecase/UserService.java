package com.master.groceryshopping.application.usecase;

import com.master.groceryshopping.application.dto.CreateUserRequest;
import com.master.groceryshopping.application.dto.UserDto;
import com.master.groceryshopping.domain.exception.UserNotFoundException;
import com.master.groceryshopping.domain.model.User;
import com.master.groceryshopping.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Application service for user-related use cases.
 * Orchestrates domain logic and coordinates with repositories.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserDto createUser(CreateUserRequest request) {
        User user = new User(request.name());
        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    @Transactional(readOnly = true)
    public UserDto getUserById(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return mapToDto(user);
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public void deleteUser(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }
        userRepository.deleteById(userId);
    }

    private UserDto mapToDto(User user) {
        return new UserDto(user.getId(), user.getName());
    }
}
