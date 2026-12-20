package com.kdhpack.backend.catalog.product.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record ProductUpsertRequest(
        @NotBlank @Size(max = 180) @Pattern(regexp = "[a-z0-9]+(?:-[a-z0-9]+)*") String slug,
        @NotBlank @Size(max = 200) String nameVi,
        @NotBlank @Size(max = 200) String nameEn,
        @NotBlank @Size(max = 5000) String shortDescriptionVi,
        @NotBlank @Size(max = 5000) String shortDescriptionEn,
        @Size(max = 20000) String fullDescriptionVi,
        @Size(max = 20000) String fullDescriptionEn,
        @NotNull UUID categoryId,
        @Size(max = 1000) @Pattern(regexp = "(?:https?://[^\\s]+|/(?!/)[^\\s]*)") String featuredImageUrl,
        @Valid @Size(max = 20) List<@Valid ProductImageRequest> images,
        @Valid @Size(max = 30) List<@Valid LocalizedTextRequest> features,
        @Valid @Size(max = 30) List<@Valid ProductApplicationRequest> applications,
        @Size(max = 200) String seoTitleVi,
        @Size(max = 200) String seoTitleEn,
        @Size(max = 320) String seoDescriptionVi,
        @Size(max = 320) String seoDescriptionEn,
        boolean published
) { }
