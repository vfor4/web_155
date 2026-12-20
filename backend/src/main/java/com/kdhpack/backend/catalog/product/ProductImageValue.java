package com.kdhpack.backend.catalog.product;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ProductImageValue {
    @Column(name = "image_url", nullable = false, length = 1000)
    private String imageUrl;
    @Column(name = "alt_vi", length = 240)
    private String altVi;
    @Column(name = "alt_en", length = 240)
    private String altEn;

    protected ProductImageValue() { }
    public ProductImageValue(String imageUrl, String altVi, String altEn) {
        this.imageUrl = imageUrl;
        this.altVi = altVi;
        this.altEn = altEn;
    }
    public String getImageUrl() { return imageUrl; }
    public String getAltVi() { return altVi; }
    public String getAltEn() { return altEn; }
}
