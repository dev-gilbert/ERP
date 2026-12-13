# Database Standards

## Engine
MySQL 8.4 LTS, InnoDB, utf8mb4. Flyway is the only schema migration mechanism. Hibernate uses validate, never update/create in shared environments. SQL uses snake_case and named constraints.

## Keys and tenant integrity
Use BIGINT generated primary keys unless documented otherwise. Tenant-owned tables include company_id. Use UNIQUE(company_id, business_key) and composite foreign keys when parent and child are tenant-owned. Index tenant-scoped access paths.

## Types
- Money: DECIMAL(19,4) plus explicit ISO currency code.
- Quantity: DECIMAL(19,6).
- Dates: DATE for business dates.
- Event times: TIMESTAMP(6), handled in UTC.
- Currency: CHAR(3); country: CHAR(2).
Never use FLOAT or DOUBLE for money. Do not assume every tenant uses RWF or one time zone.

## Lifecycle
Record created/updated timestamps and actor identity for material events. Posted financial and stock ledger entries are append-only from business APIs. Corrections use reversals or adjustments. Soft deletion is limited to eligible master data.

## Transactions
Use explicit service transaction boundaries, optimistic locking, atomic stock updates, journal balance validation and idempotency for payment/posting requests. Avoid remote calls inside long transactions.

## Migration review
Review data loss, lock duration, index size, recovery plan and compatibility before every migration. Never edit an applied migration; add a new one.
