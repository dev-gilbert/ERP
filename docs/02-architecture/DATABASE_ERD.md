# Initial Database ERD

Phase 1 establishes only the company and branch foundation. The full business schema is delivered domain-by-domain after corresponding workflows and module specifications are approved.

```mermaid
erDiagram
  COMPANIES ||--o{ BRANCHES : owns
  COMPANIES {
    bigint id PK
    varchar legal_name
    varchar display_name
    char base_currency
    varchar time_zone
    varchar status
  }
  BRANCHES {
    bigint id PK
    bigint company_id FK
    varchar code
    varchar name
    char country_code
    boolean is_head_office
    varchar status
  }
```

Future domains include users and memberships, roles and permissions, products and warehouses, stock movements, suppliers and purchasing, customers and sales, invoices and payments, chart of accounts and journals, employees and payroll, approvals, notifications and audit.

All tenant-owned relationships must be company-scoped. Expand this ERD with each domain migration and review composite tenant constraints.
