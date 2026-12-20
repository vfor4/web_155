package com.kdhpack.backend.catalog.category.dto;

import java.time.Instant;
import java.util.UUID;

public record ProductCategoryResponse(
        UUID id,
        String nameVi,
        String nameEn,
        String slug,
        String descriptionVi,
        String descriptionEn,
        int displayOrder,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) { }
