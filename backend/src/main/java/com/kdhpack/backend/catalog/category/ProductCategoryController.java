package com.kdhpack.backend.catalog.category;

import com.kdhpack.backend.catalog.category.dto.ProductCategoryResponse;
import com.kdhpack.backend.catalog.category.dto.ProductCategoryUpsertRequest;
import com.kdhpack.backend.catalog.category.mapper.ProductCategoryMapper;
import com.kdhpack.backend.common.api.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ProductCategoryController {
    private final ProductCategoryService service;
    private final ProductCategoryMapper mapper;

    public ProductCategoryController(ProductCategoryService service, ProductCategoryMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping("/public/categories")
    public ApiResponse<List<ProductCategoryResponse>> listPublic() {
        return ApiResponse.of(service.listPublic().stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/admin/categories")
    public ApiResponse<List<ProductCategoryResponse>> listAdmin() {
        return ApiResponse.of(service.listAdmin().stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/admin/categories/{id}")
    public ApiResponse<ProductCategoryResponse> get(@PathVariable UUID id) {
        return ApiResponse.of(mapper.toResponse(service.get(id)));
    }

    @PostMapping("/admin/categories")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductCategoryResponse> create(@Valid @RequestBody ProductCategoryUpsertRequest request) {
        return ApiResponse.of(mapper.toResponse(service.create(request)));
    }

    @PutMapping("/admin/categories/{id}")
    public ApiResponse<ProductCategoryResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody ProductCategoryUpsertRequest request
    ) {
        return ApiResponse.of(mapper.toResponse(service.update(id, request)));
    }

    @DeleteMapping("/admin/categories/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
