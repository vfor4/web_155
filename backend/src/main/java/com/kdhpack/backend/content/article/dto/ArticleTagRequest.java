package com.kdhpack.backend.content.article.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArticleTagRequest(@NotBlank @Size(max = 100) String vi,
                               @NotBlank @Size(max = 100) String en) { }
