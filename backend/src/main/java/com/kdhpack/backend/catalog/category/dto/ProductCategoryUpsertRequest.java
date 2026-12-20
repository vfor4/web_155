package com.kdhpack.backend.catalog.category.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProductCategoryUpsertRequest(
        @NotBlank @Size(max = 160) String nameVi,
        @NotBlank @Size(max = 160) String nameEn,
        @NotBlank @Size(max = 180) @Pattern(regexp = "[a-z0-9]+(?:-[a-z0-9]+)*") String slug,
        String descriptionVi,
        String descriptionEn,
        @Min(0) int displayOrder,
        boolean active
) { }
