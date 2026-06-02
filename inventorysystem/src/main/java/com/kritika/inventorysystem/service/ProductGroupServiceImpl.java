package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.ProductGroupRequest;
import com.kritika.inventorysystem.dto.ProductGroupResponse;
import com.kritika.inventorysystem.model.EntityStatus;
import com.kritika.inventorysystem.model.ProductGroup;
import com.kritika.inventorysystem.model.User;
import com.kritika.inventorysystem.repository.ProductGroupRepository;
import com.kritika.inventorysystem.repository.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductGroupServiceImpl implements ProductGroupService {

    private final ProductGroupRepository productGroupRepository;
    private final UserRepository userRepository;

    public ProductGroupServiceImpl(ProductGroupRepository productGroupRepository, UserRepository userRepository) {
        this.productGroupRepository = productGroupRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ProductGroupResponse create(ProductGroupRequest request) {
        validateRequiredFields(request);
        User user = getUserOrThrow(request.getUserId());

        ProductGroup productGroup = new ProductGroup();
        applyRequest(productGroup, request, user);
        return toResponse(productGroupRepository.save(productGroup));
    }

    @Override
    public List<ProductGroupResponse> getAll() {
        return productGroupRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ProductGroupResponse getById(Long id) {
        ProductGroup productGroup = productGroupRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product group not found"));
        return toResponse(productGroup);
    }

    @Override
    public ProductGroupResponse update(Long id, ProductGroupRequest request) {
        ProductGroup existing = productGroupRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product group not found"));

        mergeForUpdate(request, existing);
        validateRequiredFields(request);
        User user = getUserOrThrow(request.getUserId());
        applyRequest(existing, request, user);
        return toResponse(productGroupRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!productGroupRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product group not found");
        }
        productGroupRepository.deleteById(id);
    }

    private void applyRequest(ProductGroup productGroup, ProductGroupRequest request, User user) {
        productGroup.setName(request.getName());
        productGroup.setDescription(request.getDescription());
        productGroup.setStatus(request.getStatus() == null ? EntityStatus.ACTIVE : request.getStatus());
        productGroup.setUser(user);
    }

    private ProductGroupResponse toResponse(ProductGroup productGroup) {
        ProductGroupResponse response = new ProductGroupResponse();
        response.setId(productGroup.getId());
        response.setName(productGroup.getName());
        response.setDescription(productGroup.getDescription());
        response.setStatus(productGroup.getStatus());
        response.setUserId(productGroup.getUser().getId());
        return response;
    }

    private User getUserOrThrow(Long userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }
        return userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private void validateRequiredFields(ProductGroupRequest request) {
        if (isBlank(request.getName()) || request.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name and userId are required");
        }
    }

    private void mergeForUpdate(ProductGroupRequest request, ProductGroup existing) {
        if (request.getName() == null) {
            request.setName(existing.getName());
        }
        if (request.getDescription() == null) {
            request.setDescription(existing.getDescription());
        }
        if (request.getStatus() == null) {
            request.setStatus(existing.getStatus());
        }
        if (request.getUserId() == null) {
            request.setUserId(existing.getUser().getId());
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

