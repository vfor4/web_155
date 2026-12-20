package com.kdhpack.backend.catalog.category;

import com.kdhpack.backend.catalog.category.dto.ProductCategoryUpsertRequest;
import com.kdhpack.backend.common.exception.ConflictException;
import com.kdhpack.backend.common.exception.ResourceNotFoundException;
import com.kdhpack.backend.catalog.product.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ProductCategoryService {
    private final ProductCategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public ProductCategoryService(ProductCategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> listAdmin() {
        return categoryRepository.findAllByOrderByDisplayOrderAscNameViAsc();
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> listPublic() {
        return categoryRepository.findAllByActiveTrueOrderByDisplayOrderAscNameViAsc();
    }

    @Transactional(readOnly = true)
    public ProductCategory get(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product category", id.toString()));
    }

    @Transactional
    public ProductCategory create(ProductCategoryUpsertRequest request) {
        ensureSlugAvailable(request.slug(), null);
        return categoryRepository.save(new ProductCategory(request.nameVi().trim(), request.nameEn().trim(),
                request.slug(), request.descriptionVi(), request.descriptionEn(), request.displayOrder(), request.active()));
    }

    @Transactional
    public ProductCategory update(UUID id, ProductCategoryUpsertRequest request) {
        ProductCategory category = get(id);
        ensureSlugAvailable(request.slug(), id);
        category.update(request.nameVi().trim(), request.nameEn().trim(), request.slug(),
                request.descriptionVi(), request.descriptionEn(), request.displayOrder(), request.active());
        return category;
    }

    @Transactional
    public void delete(UUID id) {
        ProductCategory category = get(id);
        if (productRepository.existsByCategoryId(id)) {
            throw new ConflictException("A product category cannot be deleted while it contains products.");
        }
        categoryRepository.delete(category);
    }

    private void ensureSlugAvailable(String slug, UUID currentId) {
        boolean exists = currentId == null
                ? categoryRepository.existsBySlugIgnoreCase(slug)
                : categoryRepository.existsBySlugIgnoreCaseAndIdNot(slug, currentId);
        if (exists) throw new ConflictException("A product category already uses that slug.");
    }
}
