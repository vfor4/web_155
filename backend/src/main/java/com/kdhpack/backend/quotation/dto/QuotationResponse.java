package com.kdhpack.backend.quotation.dto;

import com.kdhpack.backend.quotation.QuotationStatus;

import java.time.Instant;
import java.util.UUID;

public record QuotationResponse(UUID id, String customerName, String companyName, String email,
                                String phone, String interest, String message, QuotationStatus status,
                                String internalNotes, boolean archived, Instant createdAt, Instant updatedAt) { }
