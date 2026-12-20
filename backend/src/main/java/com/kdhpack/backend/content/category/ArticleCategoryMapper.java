package com.kdhpack.backend.content.category;

import com.kdhpack.backend.content.category.dto.ArticleCategoryResponse;
import com.kdhpack.backend.content.category.dto.ArticleCategoryUpsertRequest;
import org.springframework.stereotype.Component;

@Component
public class ArticleCategoryMapper {
    public ArticleCategoryResponse toResponse(ArticleCategory category) {
        return new ArticleCategoryResponse(category.getId(), category.getNameVi(), category.getNameEn(),
                category.getSlug(), category.getDescriptionVi(), category.getDescriptionEn(),
                category.getDisplayOrder(), category.isActive(), category.getCreatedAt(), category.getUpdatedAt());
    }

    public ArticleCategory toEntity(ArticleCategoryUpsertRequest request) {
        return new ArticleCategory(request.nameVi().trim(), request.nameEn().trim(), request.slug(),
                request.descriptionVi(), request.descriptionEn(), request.displayOrder(), request.active());
    }

    public void update(ArticleCategory category, ArticleCategoryUpsertRequest request) {
        category.update(request.nameVi().trim(), request.nameEn().trim(), request.slug(),
                request.descriptionVi(), request.descriptionEn(), request.displayOrder(), request.active());
    }
}
