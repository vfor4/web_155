package com.kdhpack.backend.content.article.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ArticleUpsertRequest(
        @NotBlank @Size(max = 180) @Pattern(regexp = "[a-z0-9]+(?:-[a-z0-9]+)*") String slug,
        @NotBlank @Size(max = 240) String titleVi,
        @NotBlank @Size(max = 240) String titleEn,
        @NotBlank @Size(max = 10000) String summaryVi,
        @NotBlank @Size(max = 10000) String summaryEn,
        @NotBlank @Size(max = 100000) String contentVi,
        @NotBlank @Size(max = 100000) String contentEn,
        @NotNull UUID categoryId,
        @Size(max = 1000) @Pattern(regexp = "(?:https?://[^\\s]+|/(?!/)[^\\s]*)") String featuredImageUrl,
        @Size(max = 160) String author,
        @Size(max = 200) String seoTitleVi,
        @Size(max = 200) String seoTitleEn,
        @Size(max = 320) String seoDescriptionVi,
        @Size(max = 320) String seoDescriptionEn,
        @Valid @Size(max = 30) List<@Valid ArticleTagRequest> tags,
        boolean published,
        Instant publishedAt
) { }
