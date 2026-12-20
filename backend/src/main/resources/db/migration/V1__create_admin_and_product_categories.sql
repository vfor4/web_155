CREATE TABLE admin_users (
    id UUID PRIMARY KEY,
    email VARCHAR(190) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    display_name VARCHAR(120) NOT NULL,
    role VARCHAR(32) NOT NULL DEFAULT 'ADMIN',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_admin_users_role CHECK (role IN ('ADMIN'))
);

CREATE UNIQUE INDEX ux_admin_users_email_lower ON admin_users (LOWER(email));

CREATE TABLE product_categories (
    id UUID PRIMARY KEY,
    name_vi VARCHAR(160) NOT NULL,
    name_en VARCHAR(160) NOT NULL,
    slug VARCHAR(180) NOT NULL,
    description_vi TEXT,
    description_en TEXT,
    display_order INTEGER NOT NULL DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_product_categories_slug UNIQUE (slug)
);

CREATE INDEX ix_product_categories_order ON product_categories (active, display_order);

INSERT INTO product_categories
    (id, name_vi, name_en, slug, description_vi, description_en, display_order)
VALUES
    ('5e8edfee-67fb-4a11-8a93-021d4479c801', 'Khay xốp định hình', 'Custom Foam Trays', 'foam-trays',
     'Khay xốp được thiết kế theo hình dạng sản phẩm.', 'Foam trays designed around product shapes.', 1),
    ('5e8edfee-67fb-4a11-8a93-021d4479c802', 'Bảo vệ hàng hóa', 'Cargo Protection', 'cargo-protection',
     'Vật tư hỗ trợ bảo vệ và cố định kiện hàng.', 'Packaging materials for cargo protection and load securing.', 2),
    ('5e8edfee-67fb-4a11-8a93-021d4479c803', 'Vật tư đóng gói', 'Packaging Supplies', 'packaging',
     'Vật tư đóng gói dùng trong quy trình của nhà máy.', 'Packaging supplies for manufacturing workflows.', 3);
