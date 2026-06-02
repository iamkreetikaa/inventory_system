package com.kritika.inventorysystem.service;

import com.kritika.inventorysystem.dto.ProductRequest;
import com.kritika.inventorysystem.dto.ProductResponse;
import java.util.List;

public interface ProductService {
    ProductResponse create(ProductRequest request);
    List<ProductResponse> getAll();
    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductRequest request);
    void delete(Long id);
}
