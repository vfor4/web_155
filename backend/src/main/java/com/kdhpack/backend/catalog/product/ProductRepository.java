package com.kdhpack.backend.catalog.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    boolean existsBySlugIgnoreCase(String slug);
    boolean existsBySlugIgnoreCaseAndIdNot(String slug, UUID id);
    boolean existsByCategoryId(UUID categoryId);
    Optional<Product> findBySlug(String slug);

    @Query(value = """
            select p from Product p join p.category c
            where (:published is null or p.published = :published)
              and (:categoryActive is null or c.active = :categoryActive)
              and (:categorySlug is null or c.slug = :categorySlug)
              and (:search is null
                   or lower(p.slug) like concat(lower(:search), '%')
                   or lower(p.nameVi) like concat(lower(:search), '%')
                   or lower(p.nameEn) like concat(lower(:search), '%'))
            """,
            countQuery = """
            select count(p) from Product p join p.category c
            where (:published is null or p.published = :published)
              and (:categoryActive is null or c.active = :categoryActive)
              and (:categorySlug is null or c.slug = :categorySlug)
              and (:search is null
                   or lower(p.slug) like concat(lower(:search), '%')
                   or lower(p.nameVi) like concat(lower(:search), '%')
                   or lower(p.nameEn) like concat(lower(:search), '%'))
            """)
    Page<Product> search(
            @Param("published") Boolean published,
            @Param("categoryActive") Boolean categoryActive,
            @Param("categorySlug") String categorySlug,
            @Param("search") String search,
            Pageable pageable
    );

    Optional<Product> findBySlugAndPublishedTrueAndCategory_ActiveTrue(String slug);
}
