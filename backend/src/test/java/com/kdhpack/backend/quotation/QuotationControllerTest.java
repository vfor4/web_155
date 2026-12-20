package com.kdhpack.backend.quotation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kdhpack.backend.quotation.dto.QuotationSubmissionRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class QuotationControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired QuotationRepository repository;
    @Autowired ObjectMapper objectMapper;

    @BeforeEach void clearRequests() { repository.deleteAll(); }

    @Test
    void publicCanSubmitQuotationWithoutAuthentication() throws Exception {
        mockMvc.perform(post("/api/v1/public/quotations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequest())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").isNotEmpty())
                .andExpect(jsonPath("$.data.status").value("NEW"));
    }

    @Test
    void invalidPublicInputIsRejectedWithFieldErrors() throws Exception {
        mockMvc.perform(post("/api/v1/public/quotations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerName\":\"\",\"companyName\":\"\",\"phone\":\"invalid\",\"interest\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors.length()").value(4));
    }

    @Test
    void adminCanManageQuotationStatusNotesArchiveAndDeleteAndFilterByDate() throws Exception {
        MvcResult submitted = mockMvc.perform(post("/api/v1/public/quotations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequest())))
                .andExpect(status().isCreated()).andReturn();
        String id = objectMapper.readTree(submitted.getResponse().getContentAsString()).path("data").path("id").asText();

        mockMvc.perform(get("/api/v1/admin/quotations"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(patch("/api/v1/admin/quotations/{id}/status", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"status\":\"PROCESSING\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("PROCESSING"));
        mockMvc.perform(patch("/api/v1/admin/quotations/{id}/notes", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"internalNotes\":\"Call next Monday\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.internalNotes").value("Call next Monday"));
        mockMvc.perform(get("/api/v1/admin/quotations/{id}", id).with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk());

        String now = Instant.now().plusSeconds(5).toString();
        mockMvc.perform(get("/api/v1/admin/quotations?status=PROCESSING&createdFrom=2000-01-01T00:00:00Z&createdTo=" + now)
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1));

        mockMvc.perform(patch("/api/v1/admin/quotations/{id}/archive", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"archived\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.archived").value(true));
        mockMvc.perform(get("/api/v1/admin/quotations?archived=false")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(0));
        mockMvc.perform(delete("/api/v1/admin/quotations/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void reversedDateRangeIsRejected() throws Exception {
        mockMvc.perform(get("/api/v1/admin/quotations?createdFrom=2026-01-02T00:00:00Z&createdTo=2026-01-01T00:00:00Z")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
    }

    private QuotationSubmissionRequest validRequest() {
        return new QuotationSubmissionRequest("Nguyen Van A", "KDH Customer", "buyer@example.com",
                "+84 912 345 678", "Khay EPE, 500 units/month", "Please provide a quotation.");
    }
}
