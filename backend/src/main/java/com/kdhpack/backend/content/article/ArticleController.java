package com.kdhpack.backend.content.article;

import com.kdhpack.backend.common.api.ApiResponse;
import com.kdhpack.backend.common.api.PageResponse;
import com.kdhpack.backend.content.article.dto.ArticlePublicationRequest;
import com.kdhpack.backend.content.article.dto.ArticleResponse;
import com.kdhpack.backend.content.article.dto.ArticleUpsertRequest;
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
public class ArticleController {
    private final ArticleService service;

    public ArticleController(ArticleService service) { this.service = service; }

    @GetMapping("/public/articles")
    public ApiResponse<PageResponse<ArticleResponse>> listPublic(
            @RequestParam(required = false) @Size(max = 100) String search,
            @RequestParam(required = false) @Size(max = 180) String category,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "12") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "publishedAt") @Pattern(regexp = "createdAt|updatedAt|publishedAt|titleVi|titleEn|slug") String sortBy,
            @RequestParam(defaultValue = "DESC") @Pattern(regexp = "(?i)ASC|DESC") String direction) {
        return ApiResponse.of(service.listPublic(search, category, pageable(page, size, sortBy, direction)));
    }

    @GetMapping("/public/articles/{slug}")
    public ApiResponse<ArticleResponse> getPublic(@PathVariable String slug) {
        return ApiResponse.of(service.getPublicBySlug(slug));
    }

    @GetMapping("/admin/articles")
    public ApiResponse<PageResponse<ArticleResponse>> listAdmin(
            @RequestParam(required = false) @Size(max = 100) String search,
            @RequestParam(required = false) @Size(max = 180) String category,
            @RequestParam(required = false) Boolean published,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "12") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "createdAt") @Pattern(regexp = "createdAt|updatedAt|publishedAt|titleVi|titleEn|slug") String sortBy,
            @RequestParam(defaultValue = "DESC") @Pattern(regexp = "(?i)ASC|DESC") String direction) {
        return ApiResponse.of(service.listAdmin(search, category, published, pageable(page, size, sortBy, direction)));
    }

    @GetMapping("/admin/articles/{id}")
    public ApiResponse<ArticleResponse> getAdmin(@PathVariable UUID id) { return ApiResponse.of(service.get(id)); }

    @GetMapping("/admin/articles/slug/{slug}")
    public ApiResponse<ArticleResponse> getAdminBySlug(@PathVariable String slug) {
        return ApiResponse.of(service.getAdminBySlug(slug));
    }

    @PostMapping("/admin/articles")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ArticleResponse> create(@Valid @RequestBody ArticleUpsertRequest request) {
        return ApiResponse.of(service.create(request));
    }

    @PutMapping("/admin/articles/{id}")
    public ApiResponse<ArticleResponse> update(@PathVariable UUID id, @Valid @RequestBody ArticleUpsertRequest request) {
        return ApiResponse.of(service.update(id, request));
    }

    @PatchMapping("/admin/articles/{id}/publication")
    public ApiResponse<ArticleResponse> setPublished(@PathVariable UUID id,
                                                     @Valid @RequestBody ArticlePublicationRequest request) {
        return ApiResponse.of(service.setPublished(id, request.published()));
    }

    @DeleteMapping("/admin/articles/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) { service.delete(id); }

    private Pageable pageable(int page, int size, String sortBy, String direction) {
        return PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy));
    }
}
