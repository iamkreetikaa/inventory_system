package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.UserRequest;
import com.kritika.inventorysystem.dto.UserResponse;
import com.kritika.inventorysystem.model.User;
import com.kritika.inventorysystem.model.UserStatus;
import com.kritika.inventorysystem.repository.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        validateRequiredFields(request);
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        User user = new User();
        applyUserRequest(user, request);
        return toResponse(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return toResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        validateRequiredFieldsForUpdate(request, existingUser);
        if (!existingUser.getEmail().equals(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        applyUserRequest(existingUser, request);
        return toResponse(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        userRepository.deleteById(id);
    }

    private void applyUserRequest(User user, UserRequest request) {
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setMobileNo(request.getMobileNo());
        user.setStatus(request.getStatus() == null ? UserStatus.ACTIVE : request.getStatus());
        user.setPassword(request.getPassword());
    }

    private UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setMobileNo(user.getMobileNo());
        response.setStatus(user.getStatus());
        return response;
    }

    private void validateRequiredFields(UserRequest request) {
        if (isBlank(request.getName()) || isBlank(request.getEmail()) || isBlank(request.getMobileNo())
            || isBlank(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "name, email, mobileNo and password are required");
        }
    }

    private void validateRequiredFieldsForUpdate(UserRequest request, User existingUser) {
        if (request.getName() == null) {
            request.setName(existingUser.getName());
        }
        if (request.getEmail() == null) {
            request.setEmail(existingUser.getEmail());
        }
        if (request.getMobileNo() == null) {
            request.setMobileNo(existingUser.getMobileNo());
            
        }
        if (request.getPassword() == null) {
            request.setPassword(existingUser.getPassword());
        }

        if (isBlank(request.getName()) || isBlank(request.getEmail()) || isBlank(request.getMobileNo())
            || isBlank(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "name, email, mobileNo and password are required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

