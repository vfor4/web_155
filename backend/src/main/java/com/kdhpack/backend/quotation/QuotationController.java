package com.kdhpack.backend.quotation;

import com.kdhpack.backend.common.api.ApiResponse;
import com.kdhpack.backend.common.api.PageResponse;
import com.kdhpack.backend.common.exception.InvalidRequestException;
import com.kdhpack.backend.quotation.dto.QuotationArchiveRequest;
import com.kdhpack.backend.quotation.dto.QuotationNotesRequest;
import com.kdhpack.backend.quotation.dto.QuotationResponse;
import com.kdhpack.backend.quotation.dto.QuotationReceipt;
import com.kdhpack.backend.quotation.dto.QuotationStatusRequest;
import com.kdhpack.backend.quotation.dto.QuotationSubmissionRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@Validated
@RestController
@RequestMapping("/api/v1")
public class QuotationController {
    private final QuotationService service;

    public QuotationController(QuotationService service) { this.service = service; }

    @PostMapping("/public/quotations")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<QuotationReceipt> submit(@Valid @RequestBody QuotationSubmissionRequest request) {
        return ApiResponse.of(service.submit(request));
    }

    @GetMapping("/admin/quotations")
    public ApiResponse<PageResponse<QuotationResponse>> list(
            @RequestParam(required = false) QuotationStatus status,
            @RequestParam(defaultValue = "false") Boolean archived,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdTo,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "12") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "createdAt") @Pattern(regexp = "createdAt|updatedAt|customerName|companyName|status") String sortBy,
            @RequestParam(defaultValue = "DESC") @Pattern(regexp = "(?i)ASC|DESC") String direction) {
        if (createdFrom != null && createdTo != null && createdFrom.isAfter(createdTo)) {
            throw new InvalidRequestException("createdFrom must be earlier than or equal to createdTo.");
        }
        return ApiResponse.of(service.list(status, archived, createdFrom, createdTo,
                PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy))));
    }

    @GetMapping("/admin/quotations/{id}")
    public ApiResponse<QuotationResponse> get(@PathVariable UUID id) { return ApiResponse.of(service.get(id)); }

    @PatchMapping("/admin/quotations/{id}/status")
    public ApiResponse<QuotationResponse> updateStatus(@PathVariable UUID id,
                                                       @Valid @RequestBody QuotationStatusRequest request) {
        return ApiResponse.of(service.updateStatus(id, request.status()));
    }

    @PatchMapping("/admin/quotations/{id}/notes")
    public ApiResponse<QuotationResponse> updateNotes(@PathVariable UUID id,
                                                      @Valid @RequestBody QuotationNotesRequest request) {
        return ApiResponse.of(service.updateNotes(id, request.internalNotes()));
    }

    @PatchMapping("/admin/quotations/{id}/archive")
    public ApiResponse<QuotationResponse> archive(@PathVariable UUID id,
                                                  @Valid @RequestBody QuotationArchiveRequest request) {
        return ApiResponse.of(service.setArchived(id, request.archived()));
    }

    @DeleteMapping("/admin/quotations/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) { service.delete(id); }
}
