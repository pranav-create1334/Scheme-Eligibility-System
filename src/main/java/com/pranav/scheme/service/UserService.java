package com.pranav.scheme.service;

import com.pranav.scheme.dto.CreateUserRequest;
import com.pranav.scheme.dto.UserResponse;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

    UserResponse getUserById(Long id);
}
