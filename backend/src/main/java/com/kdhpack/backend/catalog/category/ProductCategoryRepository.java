package com.kdhpack.backend.catalog.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory, UUID> {
    List<ProductCategory> findAllByOrderByDisplayOrderAscNameViAsc();
    List<ProductCategory> findAllByActiveTrueOrderByDisplayOrderAscNameViAsc();
    boolean existsBySlugIgnoreCase(String slug);
    boolean existsBySlugIgnoreCaseAndIdNot(String slug, UUID id);
    java.util.Optional<ProductCategory> findBySlug(String slug);
}
