package com.kdhpack.backend.quotation;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "quotations")
public class Quotation {
    @Id private UUID id;
    @Column(name = "customer_name", nullable = false, length = 160) private String customerName;
    @Column(name = "company_name", nullable = false, length = 200) private String companyName;
    @Column(length = 254) private String email;
    @Column(nullable = false, length = 40) private String phone;
    @Column(nullable = false, length = 500) private String interest;
    @Column(columnDefinition = "text") private String message;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 24) private QuotationStatus status;
    @Column(name = "internal_notes", columnDefinition = "text") private String internalNotes;
    @Column(nullable = false) private boolean archived;
    @Column(name = "created_at", nullable = false, updatable = false) private Instant createdAt;
    @Column(name = "updated_at", nullable = false) private Instant updatedAt;

    protected Quotation() { }

    public Quotation(String customerName, String companyName, String email, String phone, String interest, String message) {
        id = UUID.randomUUID();
        this.customerName = customerName;
        this.companyName = companyName;
        this.email = email;
        this.phone = phone;
        this.interest = interest;
        this.message = message;
        status = QuotationStatus.NEW;
        archived = false;
    }

    public void updateStatus(QuotationStatus status) { this.status = status; }
    public void updateInternalNotes(String internalNotes) { this.internalNotes = internalNotes; }
    public void setArchived(boolean archived) { this.archived = archived; }

    @PrePersist void onCreate() { Instant now = Instant.now(); createdAt = now; updatedAt = now; }
    @PreUpdate void onUpdate() { updatedAt = Instant.now(); }
    public UUID getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getCompanyName() { return companyName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getInterest() { return interest; }
    public String getMessage() { return message; }
    public QuotationStatus getStatus() { return status; }
    public String getInternalNotes() { return internalNotes; }
    public boolean isArchived() { return archived; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
