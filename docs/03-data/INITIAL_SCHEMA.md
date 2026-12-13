# Initial Schema Specification

Phase 1 migration V1 creates only companies and branches. Identity, product, stock, sales, procurement, finance and HR tables are deliberately deferred until their domain specifications and access rules are implemented.

## companies
- id: BIGINT primary key.
- legal_name: required registered/legal name.
- display_name: required user-facing name.
- registration_number: optional registration reference.
- tax_identifier: optional tax reference with unique constraint when present.
- base_currency: required ISO 4217 currency code.
- time_zone: required IANA time-zone identifier.
- status: controlled lifecycle value.
- created_at, updated_at: UTC timestamps.

## branches
- id: BIGINT primary key.
- company_id: required foreign key to companies.
- code: unique within company.
- name: required branch name.
- address_line, city: optional location details.
- country_code: ISO 3166-1 alpha-2.
- is_head_office: branch designation.
- status: controlled lifecycle value.
- created_at, updated_at: UTC timestamps.

## Tenant integrity
The branches table includes UNIQUE(company_id, id) so later tenant-owned tables can reference a branch using a composite foreign key. All future tenant-owned relations must include company_id in the relationship where both records belong to a company.

## Migration discipline
V1 is the baseline. Never edit it after application to a shared environment. New columns, constraints and indexes are introduced in subsequent migrations. JPA entities are added only when the corresponding module is implemented; Hibernate schema validation remains enabled.
