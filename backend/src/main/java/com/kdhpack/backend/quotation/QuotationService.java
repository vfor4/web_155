package com.kdhpack.backend.quotation;

import com.kdhpack.backend.common.api.PageResponse;
import com.kdhpack.backend.common.exception.ResourceNotFoundException;
import com.kdhpack.backend.quotation.dto.QuotationResponse;
import com.kdhpack.backend.quotation.dto.QuotationReceipt;
import com.kdhpack.backend.quotation.dto.QuotationSubmissionRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class QuotationService {
    private final QuotationRepository repository;
    private final QuotationMapper mapper;

    public QuotationService(QuotationRepository repository, QuotationMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public QuotationReceipt submit(QuotationSubmissionRequest request) {
        Quotation quotation = repository.save(mapper.toEntity(request));
        return new QuotationReceipt(quotation.getId(), quotation.getStatus(), quotation.getCreatedAt());
    }

    @Transactional(readOnly = true)
    public PageResponse<QuotationResponse> list(QuotationStatus status, Boolean archived,
                                                 Instant createdFrom, Instant createdTo, Pageable pageable) {
        Page<Quotation> page = repository.search(status, archived, createdFrom, createdTo, pageable);
        return PageResponse.from(page.map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public QuotationResponse get(UUID id) { return mapper.toResponse(find(id)); }

    @Transactional
    public QuotationResponse updateStatus(UUID id, QuotationStatus status) {
        Quotation quotation = find(id);
        quotation.updateStatus(status);
        return mapper.toResponse(quotation);
    }

    @Transactional
    public QuotationResponse updateNotes(UUID id, String internalNotes) {
        Quotation quotation = find(id);
        quotation.updateInternalNotes(internalNotes == null || internalNotes.isBlank() ? null : internalNotes.trim());
        return mapper.toResponse(quotation);
    }

    @Transactional
    public QuotationResponse setArchived(UUID id, boolean archived) {
        Quotation quotation = find(id);
        quotation.setArchived(archived);
        return mapper.toResponse(quotation);
    }

    @Transactional
    public void delete(UUID id) { repository.delete(find(id)); }

    private Quotation find(UUID id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Quotation", id.toString()));
    }
}
