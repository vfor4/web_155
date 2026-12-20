package com.kdhpack.backend.content.article.dto;

import jakarta.validation.constraints.NotNull;

public record ArticlePublicationRequest(@NotNull Boolean published) { }
