CREATE TABLE article_categories (
    id UUID PRIMARY KEY,
    name_vi VARCHAR(160) NOT NULL,
    name_en VARCHAR(160) NOT NULL,
    slug VARCHAR(180) NOT NULL UNIQUE,
    description_vi TEXT,
    description_en TEXT,
    display_order INTEGER NOT NULL DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX ix_article_categories_active_order ON article_categories (active, display_order);

CREATE TABLE articles (
    id UUID PRIMARY KEY,
    category_id UUID NOT NULL REFERENCES article_categories(id) ON DELETE RESTRICT,
    slug VARCHAR(180) NOT NULL UNIQUE,
    title_vi VARCHAR(240) NOT NULL,
    title_en VARCHAR(240) NOT NULL,
    summary_vi TEXT NOT NULL,
    summary_en TEXT NOT NULL,
    content_vi TEXT NOT NULL,
    content_en TEXT NOT NULL,
    featured_image_url VARCHAR(1000),
    author VARCHAR(160),
    seo_title_vi VARCHAR(200),
    seo_title_en VARCHAR(200),
    seo_description_vi VARCHAR(320),
    seo_description_en VARCHAR(320),
    published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX ix_articles_published_date ON articles (published, published_at DESC);
CREATE INDEX ix_articles_category_published_date ON articles (category_id, published, published_at DESC);
CREATE INDEX ix_articles_slug_lower_prefix ON articles (lower(slug) text_pattern_ops);
CREATE INDEX ix_articles_title_vi_lower_prefix ON articles (lower(title_vi) text_pattern_ops);
CREATE INDEX ix_articles_title_en_lower_prefix ON articles (lower(title_en) text_pattern_ops);

CREATE TABLE article_tags (
    article_id UUID NOT NULL REFERENCES articles(id) ON DELETE CASCADE,
    display_order INTEGER NOT NULL,
    tag_vi VARCHAR(100) NOT NULL,
    tag_en VARCHAR(100) NOT NULL,
    PRIMARY KEY (article_id, display_order)
);

INSERT INTO article_categories
    (id, name_vi, name_en, slug, display_order, active)
VALUES
    ('7b5e1f09-a853-42d2-b89f-8f804dd71101', 'Kiến thức', 'Packaging Insights', 'kien-thuc', 1, TRUE),
    ('7b5e1f09-a853-42d2-b89f-8f804dd71102', 'Hướng dẫn', 'Guides', 'huong-dan', 2, TRUE);
