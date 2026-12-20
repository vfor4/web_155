package com.kdhpack.backend.quotation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record QuotationSubmissionRequest(
        @NotBlank @Size(max = 160) String customerName,
        @NotBlank @Size(max = 200) String companyName,
        @Email @Size(max = 254) String email,
        @NotBlank @Size(max = 40) @Pattern(regexp = "[0-9+() .-]{8,40}") String phone,
        @NotBlank @Size(max = 500) String interest,
        @Size(max = 5000) String message
) { }
