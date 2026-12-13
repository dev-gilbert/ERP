# Enterprise ERP

A centralized, multi-company ERP platform built with Java, JavaFX, Spring Boot and MySQL.

## Approved architecture
- Java 25 LTS and JavaFX 25 desktop client.
- Spring Boot 3.5.x centralized backend.
- MySQL 8.4 LTS with InnoDB.
- REST/JSON API over HTTPS.
- Modular monolith with shared-schema multi-tenancy.
- Maven multi-module build and Flyway migrations.
- Windows desktop first; Linux and macOS planned.

The JavaFX client never connects directly to MySQL. Business operations pass through the backend. The backend enforces authorization and company data isolation.

## Current milestone
Phase 1: Engineering Foundation. It establishes documentation, build modules, a Spring Boot health API, JavaFX desktop shell, local MySQL environment, Flyway baseline and CI. It is not a production release and does not yet implement authentication or business modules.

## Start here
1. Read the [engineering documentation index](docs/README.md).
2. Review [product requirements](docs/01-product/PRODUCT_REQUIREMENTS.md).
3. Review [system architecture](docs/02-architecture/SYSTEM_ARCHITECTURE.md).
4. Review [module specifications](docs/02-architecture/MODULE_SPECIFICATIONS.md).
5. Follow [development setup](docs/05-development/DEVELOPMENT_SETUP.md).
6. Follow the [Phase 1 runbook](docs/08-roadmap/PHASE_1_RUNBOOK.md).

## Repository layout
- docs/: product, architecture, data, security, development and operations references.
- erp-contracts/: shared API contracts.
- erp-backend/: Spring Boot REST API.
- erp-desktop/: JavaFX desktop client.
- infrastructure/: local development infrastructure.
- .github/workflows/: continuous integration.
- pom.xml: Maven reactor parent.

## Engineering principles
- Protect company data and financial integrity.
- Enforce authorization in the backend, not only in the UI.
- Use database constraints alongside application validation.
- Treat posted financial records as immutable; correct with reversals.
- Use atomic transactions for business postings.
- Version schema changes with Flyway.
- Never commit credentials, tokens, production data or private customer documents.
- Record significant architectural decisions as ADRs.

## License
No open-source license has been selected. All rights remain reserved by the repository owner until a license is explicitly added.
