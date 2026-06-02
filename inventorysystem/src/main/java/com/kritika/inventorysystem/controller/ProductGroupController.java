package com.kritika.inventorysystem.controller;

import com.kritika.inventorysystem.dto.ProductGroupRequest;
import com.kritika.inventorysystem.dto.ProductGroupResponse;
import com.kritika.inventorysystem.service.ProductGroupService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product-groups")
public class ProductGroupController {

    private final ProductGroupService productGroupService;

    public ProductGroupController(ProductGroupService productGroupService) {
        this.productGroupService = productGroupService;
    }

    @PostMapping
    public ResponseEntity<ProductGroupResponse> create(@RequestBody ProductGroupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productGroupService.create(request));
    }

    @GetMapping
    public List<ProductGroupResponse> getAll() {
        return productGroupService.getAll();
    }

    @GetMapping("/{id}")
    public ProductGroupResponse getById(@PathVariable Long id) {
        return productGroupService.getById(id);
    }

    @PutMapping("/{id}")
    public ProductGroupResponse update(@PathVariable Long id, @RequestBody ProductGroupRequest request) {
        return productGroupService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productGroupService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

