package com.kdhpack.backend.config;

import com.kdhpack.backend.auth.AdminRole;
import com.kdhpack.backend.auth.AdminUser;
import com.kdhpack.backend.auth.AdminUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AdminBootstrapRunner implements ApplicationRunner {
    private static final Logger logger = LoggerFactory.getLogger(AdminBootstrapRunner.class);

    private final AdminUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final boolean enabled;
    private final String email;
    private final String password;
    private final String displayName;

    public AdminBootstrapRunner(
            AdminUserRepository repository,
            PasswordEncoder passwordEncoder,
            @Value("${app.bootstrap-admin.enabled:false}") boolean enabled,
            @Value("${app.bootstrap-admin.email:}") String email,
            @Value("${app.bootstrap-admin.password:}") String password,
            @Value("${app.bootstrap-admin.display-name:KDH Pack Admin}") String displayName
    ) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.enabled = enabled;
        this.email = email;
        this.password = password;
        this.displayName = displayName;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (!enabled) return;
        if (email.isBlank() || password.isBlank()) {
            logger.warn("Admin bootstrap is enabled but credentials are missing; no admin account was created.");
            return;
        }
        String normalizedEmail = email.trim().toLowerCase();
        if (repository.existsByEmailIgnoreCase(normalizedEmail)) return;

        repository.save(new AdminUser(normalizedEmail, passwordEncoder.encode(password), displayName.trim(), AdminRole.ADMIN));
        logger.info("Created development admin account for {}.", normalizedEmail);
    }
}
