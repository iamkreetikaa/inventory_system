package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.UnitOfMeasureRequest;
import com.kritika.inventorysystem.dto.UnitOfMeasureResponse;
import java.util.List;

public interface UnitOfMeasureService {
    UnitOfMeasureResponse create(UnitOfMeasureRequest request);
    List<UnitOfMeasureResponse> getAll();
    UnitOfMeasureResponse getById(Long id);
    UnitOfMeasureResponse update(Long id, UnitOfMeasureRequest request);
    void delete(Long id);
}

