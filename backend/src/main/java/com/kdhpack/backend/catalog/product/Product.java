package com.kdhpack.backend.catalog.product;

import com.kdhpack.backend.catalog.category.ProductCategory;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "products")
public class Product {
    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private ProductCategory category;

    @Column(nullable = false, unique = true, length = 180)
    private String slug;
    @Column(name = "name_vi", nullable = false, length = 200)
    private String nameVi;
    @Column(name = "name_en", nullable = false, length = 200)
    private String nameEn;
    @Column(name = "short_description_vi", nullable = false, columnDefinition = "text")
    private String shortDescriptionVi;
    @Column(name = "short_description_en", nullable = false, columnDefinition = "text")
    private String shortDescriptionEn;
    @Column(name = "full_description_vi", columnDefinition = "text")
    private String fullDescriptionVi;
    @Column(name = "full_description_en", columnDefinition = "text")
    private String fullDescriptionEn;
    @Column(name = "featured_image_url", length = 1000)
    private String featuredImageUrl;
    @Column(name = "seo_title_vi", length = 200)
    private String seoTitleVi;
    @Column(name = "seo_title_en", length = 200)
    private String seoTitleEn;
    @Column(name = "seo_description_vi", length = 320)
    private String seoDescriptionVi;
    @Column(name = "seo_description_en", length = 320)
    private String seoDescriptionEn;
    @Column(nullable = false)
    private boolean published;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @OrderColumn(name = "display_order")
    @AttributeOverrides({
            @AttributeOverride(name = "imageUrl", column = @Column(name = "image_url", nullable = false, length = 1000)),
            @AttributeOverride(name = "altVi", column = @Column(name = "alt_vi", length = 240)),
            @AttributeOverride(name = "altEn", column = @Column(name = "alt_en", length = 240))
    })
    private List<ProductImageValue> images = new ArrayList<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "product_features", joinColumns = @JoinColumn(name = "product_id"))
    @OrderColumn(name = "display_order")
    @AttributeOverrides({
            @AttributeOverride(name = "vi", column = @Column(name = "text_vi", nullable = false, length = 500)),
            @AttributeOverride(name = "en", column = @Column(name = "text_en", nullable = false, length = 500))
    })
    private List<LocalizedValue> features = new ArrayList<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "product_applications", joinColumns = @JoinColumn(name = "product_id"))
    @OrderColumn(name = "display_order")
    @AttributeOverrides({
            @AttributeOverride(name = "titleVi", column = @Column(name = "title_vi", nullable = false, length = 200)),
            @AttributeOverride(name = "titleEn", column = @Column(name = "title_en", nullable = false, length = 200)),
            @AttributeOverride(name = "descriptionVi", column = @Column(name = "description_vi", length = 1000)),
            @AttributeOverride(name = "descriptionEn", column = @Column(name = "description_en", length = 1000)),
            @AttributeOverride(name = "imageUrl", column = @Column(name = "image_url", length = 1000))
    })
    private List<ProductApplicationValue> applications = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Product() { }

    public Product(
            ProductCategory category, String slug, String nameVi, String nameEn,
            String shortDescriptionVi, String shortDescriptionEn, String fullDescriptionVi, String fullDescriptionEn,
            String featuredImageUrl, String seoTitleVi, String seoTitleEn,
            String seoDescriptionVi, String seoDescriptionEn, boolean published,
            List<ProductImageValue> images, List<LocalizedValue> features, List<ProductApplicationValue> applications
    ) {
        id = UUID.randomUUID();
        update(category, slug, nameVi, nameEn, shortDescriptionVi, shortDescriptionEn, fullDescriptionVi,
                fullDescriptionEn, featuredImageUrl, seoTitleVi, seoTitleEn, seoDescriptionVi, seoDescriptionEn,
                published, images, features, applications);
    }

    public void update(
            ProductCategory category, String slug, String nameVi, String nameEn,
            String shortDescriptionVi, String shortDescriptionEn, String fullDescriptionVi, String fullDescriptionEn,
            String featuredImageUrl, String seoTitleVi, String seoTitleEn,
            String seoDescriptionVi, String seoDescriptionEn, boolean published,
            List<ProductImageValue> images, List<LocalizedValue> features,
            List<ProductApplicationValue> applications
    ) {
        this.category = category;
        this.slug = slug;
        this.nameVi = nameVi;
        this.nameEn = nameEn;
        this.shortDescriptionVi = shortDescriptionVi;
        this.shortDescriptionEn = shortDescriptionEn;
        this.fullDescriptionVi = fullDescriptionVi;
        this.fullDescriptionEn = fullDescriptionEn;
        this.featuredImageUrl = featuredImageUrl;
        this.seoTitleVi = seoTitleVi;
        this.seoTitleEn = seoTitleEn;
        this.seoDescriptionVi = seoDescriptionVi;
        this.seoDescriptionEn = seoDescriptionEn;
        this.published = published;
        replace(this.images, images);
        replace(this.features, features);
        replace(this.applications, applications);
    }

    private static <T> void replace(List<T> destination, List<T> values) {
        destination.clear();
        destination.addAll(values);
    }

    public void setPublished(boolean published) { this.published = published; }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    void onUpdate() { updatedAt = Instant.now(); }

    public UUID getId() { return id; }
    public ProductCategory getCategory() { return category; }
    public String getSlug() { return slug; }
    public String getNameVi() { return nameVi; }
    public String getNameEn() { return nameEn; }
    public String getShortDescriptionVi() { return shortDescriptionVi; }
    public String getShortDescriptionEn() { return shortDescriptionEn; }
    public String getFullDescriptionVi() { return fullDescriptionVi; }
    public String getFullDescriptionEn() { return fullDescriptionEn; }
    public String getFeaturedImageUrl() { return featuredImageUrl; }
    public String getSeoTitleVi() { return seoTitleVi; }
    public String getSeoTitleEn() { return seoTitleEn; }
    public String getSeoDescriptionVi() { return seoDescriptionVi; }
    public String getSeoDescriptionEn() { return seoDescriptionEn; }
    public boolean isPublished() { return published; }
    public List<ProductImageValue> getImages() { return images; }
    public List<LocalizedValue> getFeatures() { return features; }
    public List<ProductApplicationValue> getApplications() { return applications; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
