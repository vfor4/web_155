package com.kdhpack.backend.quotation;

import com.kdhpack.backend.quotation.dto.QuotationResponse;
import com.kdhpack.backend.quotation.dto.QuotationSubmissionRequest;
import org.springframework.stereotype.Component;

@Component
public class QuotationMapper {
    public Quotation toEntity(QuotationSubmissionRequest request) {
        return new Quotation(request.customerName().trim(), request.companyName().trim(), emptyToNull(request.email()),
                request.phone().trim(), request.interest().trim(), emptyToNull(request.message()));
    }

    public QuotationResponse toResponse(Quotation quotation) {
        return new QuotationResponse(quotation.getId(), quotation.getCustomerName(), quotation.getCompanyName(),
                quotation.getEmail(), quotation.getPhone(), quotation.getInterest(), quotation.getMessage(),
                quotation.getStatus(), quotation.getInternalNotes(), quotation.isArchived(),
                quotation.getCreatedAt(), quotation.getUpdatedAt());
    }

    private String emptyToNull(String value) { return value == null || value.isBlank() ? null : value.trim(); }
}
