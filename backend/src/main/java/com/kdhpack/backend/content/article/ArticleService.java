package com.kdhpack.backend.content.article;

import com.kdhpack.backend.common.api.PageResponse;
import com.kdhpack.backend.common.exception.ConflictException;
import com.kdhpack.backend.common.exception.ResourceNotFoundException;
import com.kdhpack.backend.content.article.dto.ArticleResponse;
import com.kdhpack.backend.content.article.dto.ArticleUpsertRequest;
import com.kdhpack.backend.content.category.ArticleCategory;
import com.kdhpack.backend.content.category.ArticleCategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;
    private final ArticleCategoryRepository categoryRepository;
    private final ArticleMapper mapper;

    public ArticleService(ArticleRepository articleRepository, ArticleCategoryRepository categoryRepository,
                          ArticleMapper mapper) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public PageResponse<ArticleResponse> listAdmin(String search, String categorySlug, Boolean published, Pageable pageable) {
        Page<Article> page = articleRepository.search(published, null, normalize(categorySlug), normalize(search), pageable);
        return PageResponse.from(page.map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public PageResponse<ArticleResponse> listPublic(String search, String categorySlug, Pageable pageable) {
        Page<Article> page = articleRepository.search(true, true, normalize(categorySlug), normalize(search), pageable);
        return PageResponse.from(page.map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public ArticleResponse get(UUID id) { return mapper.toResponse(findById(id)); }

    @Transactional(readOnly = true)
    public ArticleResponse getAdminBySlug(String slug) {
        return mapper.toResponse(articleRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Article", slug)));
    }

    @Transactional(readOnly = true)
    public ArticleResponse getPublicBySlug(String slug) {
        return mapper.toResponse(articleRepository.findBySlugAndPublishedTrueAndCategory_ActiveTrue(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Article", slug)));
    }

    @Transactional
    public ArticleResponse create(ArticleUpsertRequest request) {
        ensureSlugAvailable(request.slug(), null);
        ArticleCategory category = findCategory(request.categoryId());
        return mapper.toResponse(articleRepository.save(mapper.toEntity(request, category)));
    }

    @Transactional
    public ArticleResponse update(UUID id, ArticleUpsertRequest request) {
        Article article = findById(id);
        ensureSlugAvailable(request.slug(), id);
        mapper.update(article, request, findCategory(request.categoryId()));
        return mapper.toResponse(article);
    }

    @Transactional
    public ArticleResponse setPublished(UUID id, boolean published) {
        Article article = findById(id);
        article.setPublished(published);
        return mapper.toResponse(article);
    }

    @Transactional
    public void delete(UUID id) { articleRepository.delete(findById(id)); }

    private Article findById(UUID id) {
        return articleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Article", id.toString()));
    }

    private ArticleCategory findCategory(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article category", id.toString()));
    }

    private void ensureSlugAvailable(String slug, UUID id) {
        boolean exists = id == null ? articleRepository.existsBySlug(slug) : articleRepository.existsBySlugAndIdNot(slug, id);
        if (exists) throw new ConflictException("An article already uses that slug.");
    }

    private String normalize(String value) {
        return value == null || value.isBlank() ? null : value.trim().toLowerCase(Locale.ROOT);
    }
}
