# Coding Standards

## General
Prefer explicit cohesive code. Use constructor injection, immutable DTOs and records where suitable. Use BigDecimal for money, Instant for event timestamps and LocalDate for business dates. Avoid static mutable state.

## Backend
Controllers handle HTTP mapping and validation. Application services coordinate use cases and transactions. Domain services contain business rules. Repositories are module-owned. Never return JPA entities. Use stable business exceptions and explicit transaction boundaries. Cross-module code must not access another module's repositories directly.

## Desktop
Keep JavaFX views focused on presentation. Never block the JavaFX Application Thread with network, file, database or report work. Centralize API clients and session configuration. Handle loading, empty, error and success states. Do not store credentials in plain text.

## SQL
Use explicit columns, named constraints and indexes, tenant-scoped keys and reviewed migrations. Never edit an applied migration.

## Tests
Test rules, failures, tenant boundaries, rollback and idempotency. Use MySQL-compatible integration tests for persistence; H2 is not a substitute for MySQL behavior.
