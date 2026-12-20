package com.kdhpack.backend.auth.dto;

import com.kdhpack.backend.auth.AdminRole;

import java.util.UUID;

public record AdminUserResponse(UUID id, String email, String displayName, AdminRole role) { }
