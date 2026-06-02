package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.ProductGroupRequest;
import com.kritika.inventorysystem.dto.ProductGroupResponse;
import java.util.List;

public interface ProductGroupService {
    ProductGroupResponse create(ProductGroupRequest request);
    List<ProductGroupResponse> getAll();
    ProductGroupResponse getById(Long id);
    ProductGroupResponse update(Long id, ProductGroupRequest request);
    void delete(Long id);
}

