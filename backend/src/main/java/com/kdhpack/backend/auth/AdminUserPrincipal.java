package com.kdhpack.backend.auth;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public record AdminUserPrincipal(
        UUID id,
        String email,
        String password,
        String displayName,
        AdminRole role,
        boolean enabled
) implements UserDetails {
    public static AdminUserPrincipal from(AdminUser user) {
        return new AdminUserPrincipal(user.getId(), user.getEmail(), user.getPasswordHash(),
                user.getDisplayName(), user.getRole(), user.isEnabled());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getUsername() { return email; }

    @Override
    public String getPassword() { return password; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }
}
