package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.ProductRequest;
import com.kritika.inventorysystem.dto.ProductResponse;
import com.kritika.inventorysystem.model.Product;
import com.kritika.inventorysystem.model.User;
import com.kritika.inventorysystem.repository.ProductRepository;
import com.kritika.inventorysystem.repository.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ProductServiceImpl(ProductRepository productRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        validateRequiredFields(request);
        User user = getUserOrThrow(request.getUserId());

        Product product = new Product();
        applyRequest(product, request, user);
        return toResponse(productRepository.save(product));
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        return toResponse(product);
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product existing = productRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        mergeForUpdate(request, existing);
        validateRequiredFields(request);
        User user = getUserOrThrow(request.getUserId());
        applyRequest(existing, request, user);
        return toResponse(productRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        productRepository.deleteById(id);
    }

    private void applyRequest(Product product, ProductRequest request, User user) {
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setUnitOfMeasure(request.getUnitOfMeasure());
        product.setUser(user);
    }

    private ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setUnitOfMeasure(product.getUnitOfMeasure());
        response.setUserId(product.getUser().getId());
        return response;
    }

    private User getUserOrThrow(Long userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }
        return userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private void validateRequiredFields(ProductRequest request) {
        if (isBlank(request.getName()) || isBlank(request.getUnitOfMeasure()) || request.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "name, unitOfMeasure and userId are required");
        }
    }

    private void mergeForUpdate(ProductRequest request, Product existing) {
        if (request.getName() == null) {
            request.setName(existing.getName());
        }
        if (request.getDescription() == null) {
            request.setDescription(existing.getDescription());
        }
        if (request.getUnitOfMeasure() == null) {
            request.setUnitOfMeasure(existing.getUnitOfMeasure());
        }
        if (request.getUserId() == null) {
            request.setUserId(existing.getUser().getId());
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
