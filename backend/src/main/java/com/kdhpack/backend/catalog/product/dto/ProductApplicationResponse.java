package com.kdhpack.backend.catalog.product.dto;

public record ProductApplicationResponse(
        String titleVi,
        String titleEn,
        String descriptionVi,
        String descriptionEn,
        String imageUrl
) { }
