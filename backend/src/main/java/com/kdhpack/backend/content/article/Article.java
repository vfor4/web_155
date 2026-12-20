package com.kdhpack.backend.content.article;

import com.kdhpack.backend.content.category.ArticleCategory;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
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
@Table(name = "articles")
public class Article {
    @Id private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false) private ArticleCategory category;
    @Column(nullable = false, unique = true, length = 180) private String slug;
    @Column(name = "title_vi", nullable = false, length = 240) private String titleVi;
    @Column(name = "title_en", nullable = false, length = 240) private String titleEn;
    @Column(name = "summary_vi", nullable = false, columnDefinition = "text") private String summaryVi;
    @Column(name = "summary_en", nullable = false, columnDefinition = "text") private String summaryEn;
    @Column(name = "content_vi", nullable = false, columnDefinition = "text") private String contentVi;
    @Column(name = "content_en", nullable = false, columnDefinition = "text") private String contentEn;
    @Column(name = "featured_image_url", length = 1000) private String featuredImageUrl;
    @Column(length = 160) private String author;
    @Column(name = "seo_title_vi", length = 200) private String seoTitleVi;
    @Column(name = "seo_title_en", length = 200) private String seoTitleEn;
    @Column(name = "seo_description_vi", length = 320) private String seoDescriptionVi;
    @Column(name = "seo_description_en", length = 320) private String seoDescriptionEn;
    @Column(nullable = false) private boolean published;
    @Column(name = "published_at") private Instant publishedAt;
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "article_tags", joinColumns = @JoinColumn(name = "article_id"))
    @OrderColumn(name = "display_order")
    @AttributeOverrides({
            @AttributeOverride(name = "tagVi", column = @Column(name = "tag_vi", nullable = false, length = 100)),
            @AttributeOverride(name = "tagEn", column = @Column(name = "tag_en", nullable = false, length = 100))
    })
    private List<ArticleTagValue> tags = new ArrayList<>();
    @Column(name = "created_at", nullable = false, updatable = false) private Instant createdAt;
    @Column(name = "updated_at", nullable = false) private Instant updatedAt;

    protected Article() { }

    public Article(ArticleCategory category, String slug, String titleVi, String titleEn,
                   String summaryVi, String summaryEn, String contentVi, String contentEn,
                   String featuredImageUrl, String author, String seoTitleVi, String seoTitleEn,
                   String seoDescriptionVi, String seoDescriptionEn, boolean published, Instant publishedAt,
                   List<ArticleTagValue> tags) {
        id = UUID.randomUUID();
        update(category, slug, titleVi, titleEn, summaryVi, summaryEn, contentVi, contentEn,
                featuredImageUrl, author, seoTitleVi, seoTitleEn, seoDescriptionVi, seoDescriptionEn,
                published, publishedAt, tags);
    }

    public void update(ArticleCategory category, String slug, String titleVi, String titleEn,
                       String summaryVi, String summaryEn, String contentVi, String contentEn,
                       String featuredImageUrl, String author, String seoTitleVi, String seoTitleEn,
                       String seoDescriptionVi, String seoDescriptionEn, boolean published,
                       Instant publishedAt, List<ArticleTagValue> tags) {
        this.category = category;
        this.slug = slug;
        this.titleVi = titleVi;
        this.titleEn = titleEn;
        this.summaryVi = summaryVi;
        this.summaryEn = summaryEn;
        this.contentVi = contentVi;
        this.contentEn = contentEn;
        this.featuredImageUrl = featuredImageUrl;
        this.author = author;
        this.seoTitleVi = seoTitleVi;
        this.seoTitleEn = seoTitleEn;
        this.seoDescriptionVi = seoDescriptionVi;
        this.seoDescriptionEn = seoDescriptionEn;
        this.published = published;
        if (publishedAt != null) this.publishedAt = publishedAt;
        else if (published && this.publishedAt == null) this.publishedAt = Instant.now();
        this.tags.clear();
        this.tags.addAll(tags);
    }

    public void setPublished(boolean published) {
        this.published = published;
        if (published && publishedAt == null) publishedAt = Instant.now();
    }

    @PrePersist void onCreate() { Instant now = Instant.now(); createdAt = now; updatedAt = now; }
    @PreUpdate void onUpdate() { updatedAt = Instant.now(); }
    public UUID getId() { return id; }
    public ArticleCategory getCategory() { return category; }
    public String getSlug() { return slug; }
    public String getTitleVi() { return titleVi; }
    public String getTitleEn() { return titleEn; }
    public String getSummaryVi() { return summaryVi; }
    public String getSummaryEn() { return summaryEn; }
    public String getContentVi() { return contentVi; }
    public String getContentEn() { return contentEn; }
    public String getFeaturedImageUrl() { return featuredImageUrl; }
    public String getAuthor() { return author; }
    public String getSeoTitleVi() { return seoTitleVi; }
    public String getSeoTitleEn() { return seoTitleEn; }
    public String getSeoDescriptionVi() { return seoDescriptionVi; }
    public String getSeoDescriptionEn() { return seoDescriptionEn; }
    public boolean isPublished() { return published; }
    public Instant getPublishedAt() { return publishedAt; }
    public List<ArticleTagValue> getTags() { return tags; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
