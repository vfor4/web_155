package com.kdhpack.backend.catalog.product;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ProductApplicationValue {
    @Column(name = "title_vi", nullable = false, length = 200)
    private String titleVi;
    @Column(name = "title_en", nullable = false, length = 200)
    private String titleEn;
    @Column(name = "description_vi", length = 1000)
    private String descriptionVi;
    @Column(name = "description_en", length = 1000)
    private String descriptionEn;
    @Column(name = "image_url", length = 1000)
    private String imageUrl;

    protected ProductApplicationValue() { }
    public ProductApplicationValue(String titleVi, String titleEn, String descriptionVi, String descriptionEn, String imageUrl) {
        this.titleVi = titleVi;
        this.titleEn = titleEn;
        this.descriptionVi = descriptionVi;
        this.descriptionEn = descriptionEn;
        this.imageUrl = imageUrl;
    }
    public String getTitleVi() { return titleVi; }
    public String getTitleEn() { return titleEn; }
    public String getDescriptionVi() { return descriptionVi; }
    public String getDescriptionEn() { return descriptionEn; }
    public String getImageUrl() { return imageUrl; }
}
