package com.kdhpack.backend.quotation.dto;

import jakarta.validation.constraints.NotNull;

public record QuotationArchiveRequest(@NotNull Boolean archived) { }
