package com.kritika.inventorysystem.repository;

import com.kritika.inventorysystem.model.ProductGroup;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductGroupRepository extends JpaRepository<ProductGroup, Long> {
}

