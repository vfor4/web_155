package com.kdhpack.backend.auth.mapper;

import com.kdhpack.backend.auth.AdminUserPrincipal;
import com.kdhpack.backend.auth.dto.AdminUserResponse;
import org.springframework.stereotype.Component;

@Component
public class AdminUserMapper {
    public AdminUserResponse toResponse(AdminUserPrincipal principal) {
        return new AdminUserResponse(principal.id(), principal.email(), principal.displayName(), principal.role());
    }
}
