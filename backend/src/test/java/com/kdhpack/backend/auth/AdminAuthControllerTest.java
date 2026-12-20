package com.kdhpack.backend.auth;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class AdminAuthControllerTest {
    private static final String EMAIL = "admin@kdhpack.test";
    private static final String PASSWORD = "Valid-Admin-Password-123";

    @Autowired MockMvc mockMvc;
    @Autowired AdminUserRepository repository;
    @Autowired PasswordEncoder passwordEncoder;
    @Autowired ObjectMapper objectMapper;

    @BeforeEach
    void createAdmin() {
        repository.deleteAll();
        repository.save(new AdminUser(EMAIL, passwordEncoder.encode(PASSWORD), "Test Admin", AdminRole.ADMIN));
    }

    @Test
    void adminEndpointsRequireAuthentication() throws Exception {
        mockMvc.perform(get("/api/v1/admin/auth/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("UNAUTHENTICATED"));
    }

    @Test
    void validCredentialsCreateSessionAndLogoutInvalidatesIt() throws Exception {
        MvcResult csrfResult = mockMvc.perform(get("/api/v1/admin/auth/csrf"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode csrfBody = objectMapper.readTree(csrfResult.getResponse().getContentAsString());
        String csrfToken = csrfBody.path("data").path("token").asText();
        var csrfSession = (org.springframework.mock.web.MockHttpSession) csrfResult.getRequest().getSession(false);

        MvcResult login = mockMvc.perform(post("/api/v1/admin/auth/login")
                        .session(csrfSession)
                        .header("X-CSRF-TOKEN", csrfToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"admin@kdhpack.test","password":"Valid-Admin-Password-123"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value(EMAIL))
                .andReturn();

        assertThat(login.getRequest().getSession(false)).isNotNull();
        var session = login.getRequest().getSession(false);
        mockMvc.perform(get("/api/v1/admin/auth/me").session((org.springframework.mock.web.MockHttpSession) session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.displayName").value("Test Admin"));

        mockMvc.perform(post("/api/v1/admin/auth/logout")
                        .session((org.springframework.mock.web.MockHttpSession) session)
                        .header("X-CSRF-TOKEN", csrfToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.loggedOut").value(true));
        mockMvc.perform(get("/api/v1/admin/auth/me").session((org.springframework.mock.web.MockHttpSession) session))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void invalidCredentialsAreRejected() throws Exception {
        mockMvc.perform(post("/api/v1/admin/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"admin@kdhpack.test","password":"wrong-password"}
                                """))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));
    }

    @Test
    void csrfEndpointReturnsHeaderAndToken() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/admin/auth/csrf"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.headerName").value("X-CSRF-TOKEN"))
                .andReturn();
        JsonNode body = objectMapper.readTree(result.getResponse().getContentAsString());
        assertThat(body.path("data").path("token").asText()).isNotBlank();
    }
}
