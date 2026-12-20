package com.kdhpack.backend.content.article;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ArticleRepository extends JpaRepository<Article, UUID> {
    boolean existsBySlug(String slug);
    boolean existsBySlugAndIdNot(String slug, UUID id);
    boolean existsByCategoryId(UUID categoryId);
    Optional<Article> findBySlug(String slug);

    @Query(value = """
            select a from Article a join a.category c
            where (:published is null or a.published = :published)
              and (:categoryActive is null or c.active = :categoryActive)
              and (:categorySlug is null or c.slug = :categorySlug)
              and (:search is null
                   or lower(a.slug) like concat(lower(:search), '%')
                   or lower(a.titleVi) like concat(lower(:search), '%')
                   or lower(a.titleEn) like concat(lower(:search), '%'))
            """,
            countQuery = """
            select count(a) from Article a join a.category c
            where (:published is null or a.published = :published)
              and (:categoryActive is null or c.active = :categoryActive)
              and (:categorySlug is null or c.slug = :categorySlug)
              and (:search is null
                   or lower(a.slug) like concat(lower(:search), '%')
                   or lower(a.titleVi) like concat(lower(:search), '%')
                   or lower(a.titleEn) like concat(lower(:search), '%'))
            """)
    Page<Article> search(@Param("published") Boolean published,
                         @Param("categoryActive") Boolean categoryActive,
                         @Param("categorySlug") String categorySlug,
                         @Param("search") String search,
                         Pageable pageable);

    Optional<Article> findBySlugAndPublishedTrueAndCategory_ActiveTrue(String slug);
}
