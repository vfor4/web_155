package com.kdhpack.backend.quotation.dto;

import jakarta.validation.constraints.Size;

public record QuotationNotesRequest(@Size(max = 10000) String internalNotes) { }
