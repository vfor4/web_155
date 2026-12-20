package com.kdhpack.backend.catalog.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LocalizedTextRequest(
        @NotBlank @Size(max = 500) String vi,
        @NotBlank @Size(max = 500) String en
) { }
