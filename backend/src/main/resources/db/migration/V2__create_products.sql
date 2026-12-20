CREATE TABLE products (
    id UUID PRIMARY KEY,
    category_id UUID NOT NULL REFERENCES product_categories(id) ON DELETE RESTRICT,
    slug VARCHAR(180) NOT NULL,
    name_vi VARCHAR(200) NOT NULL,
    name_en VARCHAR(200) NOT NULL,
    short_description_vi TEXT NOT NULL,
    short_description_en TEXT NOT NULL,
    full_description_vi TEXT,
    full_description_en TEXT,
    featured_image_url VARCHAR(1000),
    seo_title_vi VARCHAR(200),
    seo_title_en VARCHAR(200),
    seo_description_vi VARCHAR(320),
    seo_description_en VARCHAR(320),
    published BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_products_slug UNIQUE (slug)
);

CREATE INDEX ix_products_published_created ON products (published, created_at DESC);
CREATE INDEX ix_products_category_published ON products (category_id, published, created_at DESC);
CREATE INDEX ix_products_slug_lower_prefix ON products (lower(slug) text_pattern_ops);
CREATE INDEX ix_products_name_vi_lower_prefix ON products (lower(name_vi) text_pattern_ops);
CREATE INDEX ix_products_name_en_lower_prefix ON products (lower(name_en) text_pattern_ops);

CREATE TABLE product_images (
    product_id UUID NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    display_order INTEGER NOT NULL,
    image_url VARCHAR(1000) NOT NULL,
    alt_vi VARCHAR(240),
    alt_en VARCHAR(240),
    PRIMARY KEY (product_id, display_order)
);

CREATE TABLE product_features (
    product_id UUID NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    display_order INTEGER NOT NULL,
    text_vi VARCHAR(500) NOT NULL,
    text_en VARCHAR(500) NOT NULL,
    PRIMARY KEY (product_id, display_order)
);

CREATE TABLE product_applications (
    product_id UUID NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    display_order INTEGER NOT NULL,
    title_vi VARCHAR(200) NOT NULL,
    title_en VARCHAR(200) NOT NULL,
    description_vi VARCHAR(1000),
    description_en VARCHAR(1000),
    image_url VARCHAR(1000),
    PRIMARY KEY (product_id, display_order)
);
