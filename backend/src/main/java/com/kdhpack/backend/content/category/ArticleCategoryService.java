package com.kdhpack.backend.content.category;

import com.kdhpack.backend.common.exception.ConflictException;
import com.kdhpack.backend.common.exception.ResourceNotFoundException;
import com.kdhpack.backend.content.article.ArticleRepository;
import com.kdhpack.backend.content.category.dto.ArticleCategoryUpsertRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ArticleCategoryService {
    private final ArticleCategoryRepository repository;
    private final ArticleRepository articleRepository;
    private final ArticleCategoryMapper mapper;

    public ArticleCategoryService(ArticleCategoryRepository repository, ArticleRepository articleRepository,
                                  ArticleCategoryMapper mapper) {
        this.repository = repository;
        this.articleRepository = articleRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ArticleCategory> list(boolean publicOnly) {
        return publicOnly ? repository.findAllByActiveTrueOrderByDisplayOrderAscNameViAsc()
                : repository.findAllByOrderByDisplayOrderAscNameViAsc();
    }

    @Transactional(readOnly = true)
    public ArticleCategory get(UUID id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Article category", id.toString()));
    }

    @Transactional
    public ArticleCategory create(ArticleCategoryUpsertRequest request) {
        ensureSlug(request.slug(), null);
        return repository.save(mapper.toEntity(request));
    }

    @Transactional
    public ArticleCategory update(UUID id, ArticleCategoryUpsertRequest request) {
        ArticleCategory category = get(id);
        ensureSlug(request.slug(), id);
        mapper.update(category, request);
        return category;
    }

    @Transactional
    public void delete(UUID id) {
        ArticleCategory category = get(id);
        if (articleRepository.existsByCategoryId(id)) {
            throw new ConflictException("An article category cannot be deleted while it contains articles.");
        }
        repository.delete(category);
    }

    private void ensureSlug(String slug, UUID currentId) {
        boolean exists = currentId == null ? repository.existsBySlug(slug) : repository.existsBySlugAndIdNot(slug, currentId);
        if (exists) throw new ConflictException("An article category already uses that slug.");
    }
}
