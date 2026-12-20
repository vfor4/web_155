package com.kdhpack.backend.catalog.product;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class LocalizedValue {
    @Column(name = "text_vi", nullable = false, length = 500)
    private String vi;
    @Column(name = "text_en", nullable = false, length = 500)
    private String en;

    protected LocalizedValue() { }
    public LocalizedValue(String vi, String en) { this.vi = vi; this.en = en; }
    public String getVi() { return vi; }
    public String getEn() { return en; }
}
