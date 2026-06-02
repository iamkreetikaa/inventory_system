package com.kritika.inventorysystem.controller;

import com.kritika.inventorysystem.dto.UnitOfMeasureRequest;
import com.kritika.inventorysystem.dto.UnitOfMeasureResponse;
import com.kritika.inventorysystem.service.UnitOfMeasureService;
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
@RequestMapping("/api/units-of-measure")
public class UnitOfMeasureController {

    private final UnitOfMeasureService unitOfMeasureService;

    public UnitOfMeasureController(UnitOfMeasureService unitOfMeasureService) {
        this.unitOfMeasureService = unitOfMeasureService;
    }

    @PostMapping
    public ResponseEntity<UnitOfMeasureResponse> create(@RequestBody UnitOfMeasureRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitOfMeasureService.create(request));
    }

    @GetMapping
    public List<UnitOfMeasureResponse> getAll() {
        return unitOfMeasureService.getAll();
    }

    @GetMapping("/{id}")
    public UnitOfMeasureResponse getById(@PathVariable Long id) {
        return unitOfMeasureService.getById(id);
    }

    @PutMapping("/{id}")
    public UnitOfMeasureResponse update(@PathVariable Long id, @RequestBody UnitOfMeasureRequest request) {
        return unitOfMeasureService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        unitOfMeasureService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

