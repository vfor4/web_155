package com.kdhpack.backend.auth.dto;

public record CsrfTokenResponse(String headerName, String parameterName, String token) { }
