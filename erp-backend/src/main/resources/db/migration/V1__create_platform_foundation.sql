CREATE TABLE companies (
    id BIGINT NOT NULL AUTO_INCREMENT,
    legal_name VARCHAR(200) NOT NULL,
    display_name VARCHAR(160) NOT NULL,
    registration_number VARCHAR(100) NULL,
    tax_identifier VARCHAR(100) NULL,
    base_currency CHAR(3) NOT NULL,
    time_zone VARCHAR(64) NOT NULL DEFAULT 'Africa/Kigali',
    status VARCHAR(24) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id),
    UNIQUE KEY uq_companies_tax_identifier (tax_identifier),
    KEY idx_companies_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE branches (
    id BIGINT NOT NULL AUTO_INCREMENT,
    company_id BIGINT NOT NULL,
    code VARCHAR(40) NOT NULL,
    name VARCHAR(160) NOT NULL,
    address_line VARCHAR(255) NULL,
    city VARCHAR(100) NULL,
    country_code CHAR(2) NOT NULL,
    is_head_office BOOLEAN NOT NULL DEFAULT FALSE,
    status VARCHAR(24) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id),
    UNIQUE KEY uq_branches_company_id_id (company_id, id),
    UNIQUE KEY uq_branches_company_code (company_id, code),
    CONSTRAINT fk_branches_company FOREIGN KEY (company_id) REFERENCES companies(id),
    KEY idx_branches_company_status (company_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
