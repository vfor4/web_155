package com.kdhpack.backend.auth;

import com.kdhpack.backend.auth.dto.AdminLoginRequest;
import com.kdhpack.backend.auth.dto.AdminUserResponse;
import com.kdhpack.backend.auth.dto.CsrfTokenResponse;
import com.kdhpack.backend.auth.mapper.AdminUserMapper;
import com.kdhpack.backend.common.api.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/auth")
public class AdminAuthController {
    private final AdminAuthService authService;
    private final AdminUserMapper adminUserMapper;
    private final SecurityContextRepository securityContextRepository;

    public AdminAuthController(
            AdminAuthService authService,
            AdminUserMapper adminUserMapper,
            SecurityContextRepository securityContextRepository
    ) {
        this.authService = authService;
        this.adminUserMapper = adminUserMapper;
        this.securityContextRepository = securityContextRepository;
    }

    @GetMapping("/csrf")
    public ApiResponse<CsrfTokenResponse> csrf(CsrfToken csrfToken) {
        return ApiResponse.of(new CsrfTokenResponse(csrfToken.getHeaderName(), csrfToken.getParameterName(), csrfToken.getToken()));
    }

    @PostMapping("/login")
    public ApiResponse<AdminUserResponse> login(
            @Valid @RequestBody AdminLoginRequest request,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse
    ) {
        Authentication authentication = authService.authenticate(request);
        if (servletRequest.getSession(false) != null) {
            servletRequest.changeSessionId();
        }
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, servletRequest, servletResponse);
        return ApiResponse.of(adminUserMapper.toResponse((AdminUserPrincipal) authentication.getPrincipal()));
    }

    @GetMapping("/me")
    public ApiResponse<AdminUserResponse> currentAdmin(@AuthenticationPrincipal AdminUserPrincipal principal) {
        return ApiResponse.of(adminUserMapper.toResponse(principal));
    }

    @PostMapping("/logout")
    public ApiResponse<Map<String, Boolean>> logout(
            Authentication authentication,
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        new SecurityContextLogoutHandler().logout(request, response, authentication);
        return ApiResponse.of(Map.of("loggedOut", true));
    }
}
