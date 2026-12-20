package com.kdhpack.backend.quotation.dto;

import com.kdhpack.backend.quotation.QuotationStatus;

import java.time.Instant;
import java.util.UUID;

public record QuotationReceipt(UUID id, QuotationStatus status, Instant createdAt) { }
