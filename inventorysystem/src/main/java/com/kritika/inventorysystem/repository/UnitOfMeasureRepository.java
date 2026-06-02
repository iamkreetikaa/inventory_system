package com.kritika.inventorysystem.repository;

import com.kritika.inventorysystem.model.UnitOfMeasure;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnitOfMeasureRepository extends JpaRepository<UnitOfMeasure, Long> {
    boolean existsByCode(String code);
}

