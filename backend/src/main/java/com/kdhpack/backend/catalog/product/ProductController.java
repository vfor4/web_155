package com.kdhpack.backend.catalog.product;

import com.kdhpack.backend.catalog.product.dto.ProductPublicationRequest;
import com.kdhpack.backend.catalog.product.dto.ProductResponse;
import com.kdhpack.backend.catalog.product.dto.ProductUpsertRequest;
import com.kdhpack.backend.common.api.ApiResponse;
import com.kdhpack.backend.common.api.PageResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Validated
@RestController
@RequestMapping("/api/v1")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/public/products")
    public ApiResponse<PageResponse<ProductResponse>> listPublic(
            @RequestParam(required = false) @Size(max = 100) String search,
            @RequestParam(required = false) @Size(max = 180) String category,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "12") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "createdAt") @Pattern(regexp = "createdAt|updatedAt|nameVi|nameEn|slug") String sortBy,
            @RequestParam(defaultValue = "DESC") @Pattern(regexp = "(?i)ASC|DESC") String direction
    ) {
        return ApiResponse.of(service.listPublic(search, category, pageable(page, size, sortBy, direction)));
    }

    @GetMapping("/public/products/{slug}")
    public ApiResponse<ProductResponse> getPublic(@PathVariable String slug) {
        return ApiResponse.of(service.getPublicBySlug(slug));
    }

    @GetMapping("/admin/products")
    public ApiResponse<PageResponse<ProductResponse>> listAdmin(
            @RequestParam(required = false) @Size(max = 100) String search,
            @RequestParam(required = false) @Size(max = 180) String category,
            @RequestParam(required = false) Boolean published,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "12") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "createdAt") @Pattern(regexp = "createdAt|updatedAt|nameVi|nameEn|slug") String sortBy,
            @RequestParam(defaultValue = "DESC") @Pattern(regexp = "(?i)ASC|DESC") String direction
    ) {
        return ApiResponse.of(service.listAdmin(search, category, published, pageable(page, size, sortBy, direction)));
    }

    @GetMapping("/admin/products/{id}")
    public ApiResponse<ProductResponse> getAdmin(@PathVariable UUID id) {
        return ApiResponse.of(service.get(id));
    }

    @GetMapping("/admin/products/slug/{slug}")
    public ApiResponse<ProductResponse> getAdminBySlug(@PathVariable String slug) {
        return ApiResponse.of(service.getAdminBySlug(slug));
    }

    @PostMapping("/admin/products")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> create(@Valid @RequestBody ProductUpsertRequest request) {
        return ApiResponse.of(service.create(request));
    }

    @PutMapping("/admin/products/{id}")
    public ApiResponse<ProductResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody ProductUpsertRequest request
    ) {
        return ApiResponse.of(service.update(id, request));
    }

    @PatchMapping("/admin/products/{id}/publication")
    public ApiResponse<ProductResponse> setPublished(
            @PathVariable UUID id,
            @Valid @RequestBody ProductPublicationRequest request
    ) {
        return ApiResponse.of(service.setPublished(id, request.published()));
    }

    @DeleteMapping("/admin/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }

    private Pageable pageable(int page, int size, String sortBy, String direction) {
        return PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy));
    }
}
