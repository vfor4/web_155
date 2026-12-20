package com.kdhpack.backend.catalog.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProductImageRequest(
        @NotBlank @Size(max = 1000) @Pattern(regexp = "(?:https?://[^\\s]+|/(?!/)[^\\s]*)") String imageUrl,
        @Size(max = 240) String altVi,
        @Size(max = 240) String altEn
) { }
