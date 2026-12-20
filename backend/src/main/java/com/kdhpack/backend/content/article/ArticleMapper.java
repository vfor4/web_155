package com.kdhpack.backend.content.article;

import com.kdhpack.backend.content.article.dto.ArticleResponse;
import com.kdhpack.backend.content.article.dto.ArticleTagRequest;
import com.kdhpack.backend.content.article.dto.ArticleTagResponse;
import com.kdhpack.backend.content.article.dto.ArticleUpsertRequest;
import com.kdhpack.backend.content.category.ArticleCategory;
import com.kdhpack.backend.content.category.ArticleCategoryMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ArticleMapper {
    private final ArticleCategoryMapper categoryMapper;

    public ArticleMapper(ArticleCategoryMapper categoryMapper) { this.categoryMapper = categoryMapper; }

    public Article toEntity(ArticleUpsertRequest request, ArticleCategory category) {
        return new Article(category, request.slug(), request.titleVi().trim(), request.titleEn().trim(),
                request.summaryVi().trim(), request.summaryEn().trim(), request.contentVi(), request.contentEn(),
                emptyToNull(request.featuredImageUrl()), emptyToNull(request.author()), request.seoTitleVi(),
                request.seoTitleEn(), request.seoDescriptionVi(), request.seoDescriptionEn(), request.published(),
                request.publishedAt(), mapTags(request.tags()));
    }

    public void update(Article article, ArticleUpsertRequest request, ArticleCategory category) {
        article.update(category, request.slug(), request.titleVi().trim(), request.titleEn().trim(),
                request.summaryVi().trim(), request.summaryEn().trim(), request.contentVi(), request.contentEn(),
                emptyToNull(request.featuredImageUrl()), emptyToNull(request.author()), request.seoTitleVi(),
                request.seoTitleEn(), request.seoDescriptionVi(), request.seoDescriptionEn(), request.published(),
                request.publishedAt(), mapTags(request.tags()));
    }

    public ArticleResponse toResponse(Article article) {
        return new ArticleResponse(article.getId(), article.getSlug(), article.getTitleVi(), article.getTitleEn(),
                article.getSummaryVi(), article.getSummaryEn(), article.getContentVi(), article.getContentEn(),
                categoryMapper.toResponse(article.getCategory()), article.getFeaturedImageUrl(), article.getAuthor(),
                article.getTags().stream().map(tag -> new ArticleTagResponse(tag.getTagVi(), tag.getTagEn())).toList(),
                article.getSeoTitleVi(), article.getSeoTitleEn(), article.getSeoDescriptionVi(), article.getSeoDescriptionEn(),
                article.isPublished(), article.getPublishedAt(), article.getCreatedAt(), article.getUpdatedAt());
    }

    private List<ArticleTagValue> mapTags(List<ArticleTagRequest> tags) {
        if (tags == null) return List.of();
        return tags.stream().map(tag -> new ArticleTagValue(tag.vi().trim(), tag.en().trim())).toList();
    }

    private String emptyToNull(String value) { return value == null || value.isBlank() ? null : value.trim(); }
}
