package com.kdhpack.backend.catalog.product;

import com.kdhpack.backend.catalog.category.ProductCategory;
import com.kdhpack.backend.catalog.category.ProductCategoryRepository;
import com.kdhpack.backend.catalog.product.dto.ProductUpsertRequest;
import com.kdhpack.backend.catalog.product.dto.ProductResponse;
import com.kdhpack.backend.catalog.product.mapper.ProductMapper;
import com.kdhpack.backend.common.api.PageResponse;
import com.kdhpack.backend.common.exception.ConflictException;
import com.kdhpack.backend.common.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository productRepository, ProductCategoryRepository categoryRepository, ProductMapper mapper) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> listAdmin(String search, String categorySlug, Boolean published, Pageable pageable) {
        return PageResponse.from(productRepository.search(published, null, normalize(categorySlug), normalize(search), pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> listPublic(String search, String categorySlug, Pageable pageable) {
        return PageResponse.from(productRepository.search(true, true, normalize(categorySlug), normalize(search), pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public ProductResponse get(UUID id) {
        return mapper.toResponse(findById(id));
    }

    @Transactional(readOnly = true)
    public ProductResponse getAdminBySlug(String slug) {
        return mapper.toResponse(productRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product", slug)));
    }

    @Transactional(readOnly = true)
    public ProductResponse getPublicBySlug(String slug) {
        return mapper.toResponse(productRepository.findBySlugAndPublishedTrueAndCategory_ActiveTrue(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product", slug)));
    }

    @Transactional
    public ProductResponse create(ProductUpsertRequest request) {
        ensureSlugAvailable(request.slug(), null);
        ProductCategory category = findCategory(request.categoryId());
        return mapper.toResponse(productRepository.save(mapper.toEntity(request, category)));
    }

    @Transactional
    public ProductResponse update(UUID id, ProductUpsertRequest request) {
        Product product = findById(id);
        ensureSlugAvailable(request.slug(), id);
        mapper.update(product, request, findCategory(request.categoryId()));
        return mapper.toResponse(product);
    }

    @Transactional
    public ProductResponse setPublished(UUID id, boolean published) {
        Product product = findById(id);
        product.setPublished(published);
        return mapper.toResponse(product);
    }

    @Transactional
    public void delete(UUID id) {
        productRepository.delete(findById(id));
    }

    private Product findById(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", id.toString()));
    }

    private ProductCategory findCategory(UUID categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Product category", categoryId.toString()));
    }

    private void ensureSlugAvailable(String slug, UUID currentId) {
        boolean exists = currentId == null
                ? productRepository.existsBySlugIgnoreCase(slug)
                : productRepository.existsBySlugIgnoreCaseAndIdNot(slug, currentId);
        if (exists) throw new ConflictException("A product already uses that slug.");
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) return null;
        return value.trim().toLowerCase(Locale.ROOT);
    }
}
