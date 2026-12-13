# Enterprise ERP

A centralized, multi-company Enterprise Resource Planning platform built with Java, JavaFX, Spring Boot, and MySQL.

## Product direction

- **Desktop client:** JavaFX, distributed first for Windows.
- **Backend:** Java and Spring Boot, deployed centrally.
- **Database:** MySQL 8.4 LTS with InnoDB.
- **API:** Versioned REST/JSON over HTTPS.
- **Architecture:** Modular monolith with explicit module boundaries.
- **Tenant model:** Shared database/schema with backend-enforced company isolation.
- **Build:** Maven multi-module project.
- **Schema management:** Flyway migrations.

The JavaFX client never connects directly to MySQL. All business operations pass through the authenticated backend.

## Project status

**Phase 1: Engineering foundation** is the current milestone. It establishes the repository standards, documentation, build structure, backend health endpoint, desktop shell, local development environment, and CI checks. It does not yet implement production authentication or business modules.

## Start here

1. Read [the documentation index](docs/README.md).
2. Review [the product requirements](docs/01-product/PRODUCT_REQUIREMENTS.md).
3. Review [the system architecture](docs/02-architecture/SYSTEM_ARCHITECTURE.md).
4. Follow [the development setup](docs/05-development/DEVELOPMENT_SETUP.md).
5. Follow [the Phase 1 implementation plan](docs/08-roadmap/PHASE_1_FOUNDATION.md).

## Repository structure

```text
erp/
├── docs/                 Product, architecture, database, security and delivery docs
├── erp-backend/          Spring Boot REST API
├── erp-desktop/          JavaFX desktop client
├── erp-contracts/        Shared API contracts and enums
├── infrastructure/       Local MySQL and deployment assets
├── .github/workflows/    CI automation
├── pom.xml               Maven parent
└── mvnw / mvnw.cmd       Maven Wrapper
```

## Development principles

- Preserve company and financial data integrity.
- Enforce authorization in the backend, never only in the UI.
- Use database constraints in addition to application validation.
- Keep posted financial records immutable; correct them with reversals.
- Use atomic transactions for business operations spanning modules.
- Version all database changes with Flyway.
- Never commit credentials, tokens, production data, or private customer documents.
- Make every architectural change reviewable and document significant decisions in ADRs.

## License

The project license has not yet been selected. Until a license is added, all rights remain reserved by the repository owner.
