package com.kdhpack.backend.catalog.category.dto;

import java.util.UUID;

public record ProductCategorySummary(UUID id, String nameVi, String nameEn, String slug) { }
