package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.UserRequest;
import com.kritika.inventorysystem.dto.UserResponse;
import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UserRequest request);
    void deleteUser(Long id);
}

