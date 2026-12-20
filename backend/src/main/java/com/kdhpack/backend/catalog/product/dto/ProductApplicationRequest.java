package com.kdhpack.backend.catalog.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProductApplicationRequest(
        @NotBlank @Size(max = 200) String titleVi,
        @NotBlank @Size(max = 200) String titleEn,
        @Size(max = 1000) String descriptionVi,
        @Size(max = 1000) String descriptionEn,
        @Size(max = 1000) @Pattern(regexp = "(?:https?://[^\\s]+|/(?!/)[^\\s]*)") String imageUrl
) { }
