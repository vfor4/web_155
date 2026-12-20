package com.kdhpack.backend.catalog.category;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "product_categories")
public class ProductCategory {
    @Id
    private UUID id;

    @Column(name = "name_vi", nullable = false, length = 160)
    private String nameVi;

    @Column(name = "name_en", nullable = false, length = 160)
    private String nameEn;

    @Column(nullable = false, unique = true, length = 180)
    private String slug;

    @Column(name = "description_vi", columnDefinition = "text")
    private String descriptionVi;

    @Column(name = "description_en", columnDefinition = "text")
    private String descriptionEn;

    @Column(name = "display_order", nullable = false)
    private int displayOrder;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ProductCategory() { }

    public ProductCategory(
            String nameVi,
            String nameEn,
            String slug,
            String descriptionVi,
            String descriptionEn,
            int displayOrder,
            boolean active
    ) {
        this.id = UUID.randomUUID();
        update(nameVi, nameEn, slug, descriptionVi, descriptionEn, displayOrder, active);
    }

    public void update(
            String nameVi,
            String nameEn,
            String slug,
            String descriptionVi,
            String descriptionEn,
            int displayOrder,
            boolean active
    ) {
        this.nameVi = nameVi;
        this.nameEn = nameEn;
        this.slug = slug;
        this.descriptionVi = descriptionVi;
        this.descriptionEn = descriptionEn;
        this.displayOrder = displayOrder;
        this.active = active;
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    void onUpdate() { updatedAt = Instant.now(); }

    public UUID getId() { return id; }
    public String getNameVi() { return nameVi; }
    public String getNameEn() { return nameEn; }
    public String getSlug() { return slug; }
    public String getDescriptionVi() { return descriptionVi; }
    public String getDescriptionEn() { return descriptionEn; }
    public int getDisplayOrder() { return displayOrder; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
