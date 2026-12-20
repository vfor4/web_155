package com.kdhpack.backend.quotation;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.UUID;

public interface QuotationRepository extends JpaRepository<Quotation, UUID> {
    @Query(value = """
            select q from Quotation q
            where (:status is null or q.status = :status)
              and (:archived is null or q.archived = :archived)
              and (:createdFrom is null or q.createdAt >= :createdFrom)
              and (:createdTo is null or q.createdAt <= :createdTo)
            """,
            countQuery = """
            select count(q) from Quotation q
            where (:status is null or q.status = :status)
              and (:archived is null or q.archived = :archived)
              and (:createdFrom is null or q.createdAt >= :createdFrom)
              and (:createdTo is null or q.createdAt <= :createdTo)
            """)
    Page<Quotation> search(@Param("status") QuotationStatus status,
                           @Param("archived") Boolean archived,
                           @Param("createdFrom") Instant createdFrom,
                           @Param("createdTo") Instant createdTo,
                           Pageable pageable);
}
