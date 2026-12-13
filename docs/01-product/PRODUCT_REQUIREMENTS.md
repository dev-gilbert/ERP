# Product Requirements

Status: Approved baseline for Phase 1.

## Vision
Deliver a dependable modular ERP that lets multiple independent companies manage core operations through one centrally hosted platform and desktop client.

## Target users
Platform operator; company owner/administrator; finance user; sales user; procurement user; inventory user; HR/payroll user; employee.

## Functional domains
1. Identity and access management.
2. Company, branch and department administration.
3. Inventory and warehouse management.
4. Procurement and supplier management.
5. Sales, customer management and invoicing.
6. Double-entry accounting and finance.
7. Human resources and payroll.
8. Workflow, approvals and notifications.
9. Reporting and analytics.
10. Integrations and platform administration.

## Phase 1 scope
Repository standards, documentation, Maven modules, Spring Boot skeleton, JavaFX shell, MySQL development environment, Flyway baseline, health endpoint, desktop connectivity and CI.

Authentication, complete authorization, business workflows, production deployment and offline transactions are not Phase 1 deliverables.

## Product principles
- Server-side records are authoritative.
- Company data is isolated on every backend operation.
- Branch and warehouse scope is enforced where applicable.
- Financial postings are balanced and auditable.
- Inventory changes are represented by movements.
- Cross-domain postings commit atomically.
- Configuration is preferred over hard-coded country or industry assumptions.
- Desktop clients are untrusted API consumers, never data authorities.

## Non-functional requirements
Security: TLS, strong password hashing, MFA, least-privilege authorization, tenant isolation, auditability and secret management.
Integrity: ACID transactions, constraints, verified backup/restore, idempotency and immutable posted financial records.
Performance: pagination, tenant-scoped indexes, non-blocking JavaFX calls and measured performance baselines.
Maintainability: modular monolith, versioned REST API, Flyway, automated tests and ADRs.

## Assumptions
Central deployment; Windows desktop first; JavaFX clients use Spring Boot REST; MySQL 8.4 LTS; online-dependent initial release. Tax, payroll and statutory rules must be configurable and validated per jurisdiction.

## Success
Commercial release requires proven tenant isolation, financial correctness, security, recovery, performance and user acceptance. Screens alone are not a release criterion.
