package com.kdhpack.backend.catalog.product.mapper;

import com.kdhpack.backend.catalog.category.ProductCategory;
import com.kdhpack.backend.catalog.category.mapper.ProductCategoryMapper;
import com.kdhpack.backend.catalog.product.LocalizedValue;
import com.kdhpack.backend.catalog.product.Product;
import com.kdhpack.backend.catalog.product.ProductApplicationValue;
import com.kdhpack.backend.catalog.product.ProductImageValue;
import com.kdhpack.backend.catalog.product.dto.LocalizedTextRequest;
import com.kdhpack.backend.catalog.product.dto.LocalizedTextResponse;
import com.kdhpack.backend.catalog.product.dto.ProductApplicationRequest;
import com.kdhpack.backend.catalog.product.dto.ProductApplicationResponse;
import com.kdhpack.backend.catalog.product.dto.ProductImageRequest;
import com.kdhpack.backend.catalog.product.dto.ProductImageResponse;
import com.kdhpack.backend.catalog.product.dto.ProductResponse;
import com.kdhpack.backend.catalog.product.dto.ProductUpsertRequest;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductMapper {
    private final ProductCategoryMapper categoryMapper;

    public ProductMapper(ProductCategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    public Product toEntity(ProductUpsertRequest request, ProductCategory category) {
        return new Product(category, request.slug(), request.nameVi().trim(), request.nameEn().trim(),
                request.shortDescriptionVi().trim(), request.shortDescriptionEn().trim(),
                request.fullDescriptionVi(), request.fullDescriptionEn(), emptyToNull(request.featuredImageUrl()),
                request.seoTitleVi(), request.seoTitleEn(), request.seoDescriptionVi(), request.seoDescriptionEn(),
                request.published(), mapImages(request.images()), mapFeatures(request.features()),
                mapApplications(request.applications()));
    }

    public void update(Product product, ProductUpsertRequest request, ProductCategory category) {
        product.update(category, request.slug(), request.nameVi().trim(), request.nameEn().trim(),
                request.shortDescriptionVi().trim(), request.shortDescriptionEn().trim(),
                request.fullDescriptionVi(), request.fullDescriptionEn(), emptyToNull(request.featuredImageUrl()),
                request.seoTitleVi(), request.seoTitleEn(), request.seoDescriptionVi(), request.seoDescriptionEn(),
                request.published(), mapImages(request.images()), mapFeatures(request.features()),
                mapApplications(request.applications()));
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getSlug(), product.getNameVi(), product.getNameEn(),
                product.getShortDescriptionVi(), product.getShortDescriptionEn(), product.getFullDescriptionVi(),
                product.getFullDescriptionEn(), categoryMapper.toSummary(product.getCategory()), product.getFeaturedImageUrl(),
                product.getImages().stream().map(this::toImageResponse).toList(),
                product.getFeatures().stream().map(value -> new LocalizedTextResponse(value.getVi(), value.getEn())).toList(),
                product.getApplications().stream().map(this::toApplicationResponse).toList(),
                product.getSeoTitleVi(), product.getSeoTitleEn(), product.getSeoDescriptionVi(),
                product.getSeoDescriptionEn(), product.isPublished(), product.getCreatedAt(), product.getUpdatedAt());
    }

    private List<ProductImageValue> mapImages(List<ProductImageRequest> values) {
        if (values == null) return List.of();
        return values.stream().map(image -> new ProductImageValue(image.imageUrl().trim(), image.altVi(), image.altEn())).toList();
    }

    private List<LocalizedValue> mapFeatures(List<LocalizedTextRequest> values) {
        if (values == null) return List.of();
        return values.stream().map(value -> new LocalizedValue(value.vi().trim(), value.en().trim())).toList();
    }

    private List<ProductApplicationValue> mapApplications(List<ProductApplicationRequest> values) {
        if (values == null) return List.of();
        return values.stream().map(value -> new ProductApplicationValue(value.titleVi().trim(), value.titleEn().trim(),
                value.descriptionVi(), value.descriptionEn(), emptyToNull(value.imageUrl()))).toList();
    }

    private ProductImageResponse toImageResponse(ProductImageValue image) {
        return new ProductImageResponse(image.getImageUrl(), image.getAltVi(), image.getAltEn());
    }

    private ProductApplicationResponse toApplicationResponse(ProductApplicationValue application) {
        return new ProductApplicationResponse(application.getTitleVi(), application.getTitleEn(),
                application.getDescriptionVi(), application.getDescriptionEn(), application.getImageUrl());
    }

    private String emptyToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
