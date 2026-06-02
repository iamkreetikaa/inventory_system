package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.UnitOfMeasureRequest;
import com.kritika.inventorysystem.dto.UnitOfMeasureResponse;
import com.kritika.inventorysystem.model.EntityStatus;
import com.kritika.inventorysystem.model.UnitOfMeasure;
import com.kritika.inventorysystem.model.User;
import com.kritika.inventorysystem.repository.UnitOfMeasureRepository;
import com.kritika.inventorysystem.repository.UserRepository;
import java.util.List;
import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UnitOfMeasureServiceImpl implements UnitOfMeasureService {

    private final UnitOfMeasureRepository unitOfMeasureRepository;
    private final UserRepository userRepository;

    public UnitOfMeasureServiceImpl(UnitOfMeasureRepository unitOfMeasureRepository, UserRepository userRepository) {
        this.unitOfMeasureRepository = unitOfMeasureRepository;
        this.userRepository = userRepository;
    }

    @Override
    public UnitOfMeasureResponse create(UnitOfMeasureRequest request) {
        validateRequiredFields(request);
        if (unitOfMeasureRepository.existsByCode(request.getCode())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "code already exists");
        }
        User user = getUserOrThrow(request.getUserId());

        UnitOfMeasure unitOfMeasure = new UnitOfMeasure();
        applyRequest(unitOfMeasure, request, user);
        return toResponse(unitOfMeasureRepository.save(unitOfMeasure));
    }

    @Override
    public List<UnitOfMeasureResponse> getAll() {
        return unitOfMeasureRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public UnitOfMeasureResponse getById(Long id) {
        UnitOfMeasure unitOfMeasure = unitOfMeasureRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Unit of measure not found"));
        return toResponse(unitOfMeasure);
    }

    @Override
    public UnitOfMeasureResponse update(Long id, UnitOfMeasureRequest request) {
        UnitOfMeasure existing = unitOfMeasureRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Unit of measure not found"));

        mergeForUpdate(request, existing);
        validateRequiredFields(request);
        if (!existing.getCode().equals(request.getCode()) && unitOfMeasureRepository.existsByCode(request.getCode())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "code already exists");
        }
        User user = getUserOrThrow(request.getUserId());
        applyRequest(existing, request, user);
        return toResponse(unitOfMeasureRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!unitOfMeasureRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Unit of measure not found");
        }
        unitOfMeasureRepository.deleteById(id);
    }

    private void applyRequest(UnitOfMeasure unitOfMeasure, UnitOfMeasureRequest request, User user) {
        unitOfMeasure.setName(request.getName());
        unitOfMeasure.setCode(request.getCode());
        unitOfMeasure.setDescription(request.getDescription());
        unitOfMeasure.setStatus(request.getStatus() == null ? EntityStatus.ACTIVE : request.getStatus());
        unitOfMeasure.setUser(user);
    }

    private UnitOfMeasureResponse toResponse(UnitOfMeasure unitOfMeasure) {
        UnitOfMeasureResponse response = new UnitOfMeasureResponse();
        response.setId(unitOfMeasure.getId());
        response.setName(unitOfMeasure.getName());
        response.setCode(unitOfMeasure.getCode());
        response.setDescription(unitOfMeasure.getDescription());
        response.setStatus(unitOfMeasure.getStatus());
        response.setUserId(unitOfMeasure.getUser().getId());
        return response;
    }

    private User getUserOrThrow(Long userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }
        return userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private void validateRequiredFields(UnitOfMeasureRequest request) {
        if (isBlank(request.getName()) || isBlank(request.getCode()) || request.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name, code and userId are required");
        }
    }

    private void mergeForUpdate(UnitOfMeasureRequest request, UnitOfMeasure existing) {
        if (request.getName() == null) {
            request.setName(existing.getName());
        }
        if (request.getCode() == null) {
            request.setCode(existing.getCode());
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

