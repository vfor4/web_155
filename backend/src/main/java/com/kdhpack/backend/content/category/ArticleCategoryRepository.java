package com.kdhpack.backend.content.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ArticleCategoryRepository extends JpaRepository<ArticleCategory, UUID> {
    List<ArticleCategory> findAllByOrderByDisplayOrderAscNameViAsc();
    List<ArticleCategory> findAllByActiveTrueOrderByDisplayOrderAscNameViAsc();
    boolean existsBySlug(String slug);
    boolean existsBySlugAndIdNot(String slug, UUID id);
}
