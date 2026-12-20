package com.kdhpack.backend.quotation.dto;

import com.kdhpack.backend.quotation.QuotationStatus;
import jakarta.validation.constraints.NotNull;

public record QuotationStatusRequest(@NotNull QuotationStatus status) { }
