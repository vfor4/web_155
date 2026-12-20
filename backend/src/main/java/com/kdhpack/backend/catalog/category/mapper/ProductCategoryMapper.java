package com.kdhpack.backend.catalog.category.mapper;

import com.kdhpack.backend.catalog.category.ProductCategory;
import com.kdhpack.backend.catalog.category.dto.ProductCategoryResponse;
import com.kdhpack.backend.catalog.category.dto.ProductCategorySummary;
import org.springframework.stereotype.Component;

@Component
public class ProductCategoryMapper {
    public ProductCategoryResponse toResponse(ProductCategory category) {
        return new ProductCategoryResponse(category.getId(), category.getNameVi(), category.getNameEn(),
                category.getSlug(), category.getDescriptionVi(), category.getDescriptionEn(),
                category.getDisplayOrder(), category.isActive(), category.getCreatedAt(), category.getUpdatedAt());
    }

    public ProductCategorySummary toSummary(ProductCategory category) {
        return new ProductCategorySummary(category.getId(), category.getNameVi(), category.getNameEn(), category.getSlug());
    }
}
