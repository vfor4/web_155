package com.kdhpack.backend.content.article.dto;

import com.kdhpack.backend.content.category.dto.ArticleCategoryResponse;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ArticleResponse(UUID id, String slug, String titleVi, String titleEn,
                              String summaryVi, String summaryEn, String contentVi, String contentEn,
                              ArticleCategoryResponse category, String featuredImageUrl, String author,
                              List<ArticleTagResponse> tags, String seoTitleVi, String seoTitleEn,
                              String seoDescriptionVi, String seoDescriptionEn,
                              boolean published, Instant publishedAt, Instant createdAt, Instant updatedAt) { }
