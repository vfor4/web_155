package com.kdhpack.backend.catalog.product.dto;

import com.kdhpack.backend.catalog.category.dto.ProductCategorySummary;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String slug,
        String nameVi,
        String nameEn,
        String shortDescriptionVi,
        String shortDescriptionEn,
        String fullDescriptionVi,
        String fullDescriptionEn,
        ProductCategorySummary category,
        String featuredImageUrl,
        List<ProductImageResponse> images,
        List<LocalizedTextResponse> features,
        List<ProductApplicationResponse> applications,
        String seoTitleVi,
        String seoTitleEn,
        String seoDescriptionVi,
        String seoDescriptionEn,
        boolean published,
        Instant createdAt,
        Instant updatedAt
) { }
