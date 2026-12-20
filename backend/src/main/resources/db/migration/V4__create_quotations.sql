CREATE TABLE quotations (
    id UUID PRIMARY KEY,
    customer_name VARCHAR(160) NOT NULL,
    company_name VARCHAR(200) NOT NULL,
    email VARCHAR(254),
    phone VARCHAR(40) NOT NULL,
    interest VARCHAR(500) NOT NULL,
    message TEXT,
    status VARCHAR(24) NOT NULL DEFAULT 'NEW',
    internal_notes TEXT,
    archived BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_quotations_status CHECK (status IN ('NEW', 'CONTACTED', 'PROCESSING', 'COMPLETED', 'CANCELLED'))
);

CREATE INDEX ix_quotations_status_created ON quotations (status, created_at DESC);
CREATE INDEX ix_quotations_archived_created ON quotations (archived, created_at DESC);
