package com.kdhpack.backend.content.article;

import jakarta.persistence.Embeddable;

@Embeddable
public class ArticleTagValue {
    private String tagVi;
    private String tagEn;

    protected ArticleTagValue() { }
    public ArticleTagValue(String tagVi, String tagEn) { this.tagVi = tagVi; this.tagEn = tagEn; }
    public String getTagVi() { return tagVi; }
    public String getTagEn() { return tagEn; }
}
