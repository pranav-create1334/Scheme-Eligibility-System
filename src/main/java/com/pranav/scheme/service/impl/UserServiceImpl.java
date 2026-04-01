package com.pranav.scheme.service.impl;

import com.pranav.scheme.dto.CreateUserRequest;
import com.pranav.scheme.dto.UserResponse;
import com.pranav.scheme.entity.User;
import com.pranav.scheme.exception.ResourceConflictException;
import com.pranav.scheme.exception.ResourceNotFoundException;
import com.pranav.scheme.repository.UserRepository;
import com.pranav.scheme.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        userRepository.findByEmail(request.getEmail())
                .ifPresent(u -> {
                    throw new ResourceConflictException("Email already exists");
                });

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .age(request.getAge())
                .category(request.getCategory())
                .income(request.getIncome())
                .state(request.getState())
                .build();

        User saved = userRepository.save(user);

        return mapToResponse(saved);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return mapToResponse(user);
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .age(user.getAge())
                .category(user.getCategory())
                .income(user.getIncome())
                .state(user.getState())
                .build();
    }
}
