package com.kdhpack.backend.content.category.dto;

import java.time.Instant;
import java.util.UUID;

public record ArticleCategoryResponse(UUID id, String nameVi, String nameEn, String slug,
                                      String descriptionVi, String descriptionEn, int displayOrder,
                                      boolean active, Instant createdAt, Instant updatedAt) { }
