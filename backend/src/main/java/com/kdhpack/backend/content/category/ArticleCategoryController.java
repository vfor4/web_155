package com.kdhpack.backend.content.category;

import com.kdhpack.backend.common.api.ApiResponse;
import com.kdhpack.backend.content.category.dto.ArticleCategoryResponse;
import com.kdhpack.backend.content.category.dto.ArticleCategoryUpsertRequest;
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
public class ArticleCategoryController {
    private final ArticleCategoryService service;
    private final ArticleCategoryMapper mapper;

    public ArticleCategoryController(ArticleCategoryService service, ArticleCategoryMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping("/public/article-categories")
    public ApiResponse<List<ArticleCategoryResponse>> listPublic() {
        return ApiResponse.of(service.list(true).stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/admin/article-categories")
    public ApiResponse<List<ArticleCategoryResponse>> listAdmin() {
        return ApiResponse.of(service.list(false).stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/admin/article-categories/{id}")
    public ApiResponse<ArticleCategoryResponse> get(@PathVariable UUID id) {
        return ApiResponse.of(mapper.toResponse(service.get(id)));
    }

    @PostMapping("/admin/article-categories")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ArticleCategoryResponse> create(@Valid @RequestBody ArticleCategoryUpsertRequest request) {
        return ApiResponse.of(mapper.toResponse(service.create(request)));
    }

    @PutMapping("/admin/article-categories/{id}")
    public ApiResponse<ArticleCategoryResponse> update(@PathVariable UUID id,
                                                       @Valid @RequestBody ArticleCategoryUpsertRequest request) {
        return ApiResponse.of(mapper.toResponse(service.update(id, request)));
    }

    @DeleteMapping("/admin/article-categories/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) { service.delete(id); }
}
