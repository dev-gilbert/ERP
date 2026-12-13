# Phase 1: Engineering Foundation

Status: In progress. Branch: phase-1-foundation.

## Goal
Reproducible local development foundation with a working desktop-to-backend health check.

## Scope
Repository standards; Maven parent with contracts/backend/desktop; Spring Boot REST app; JavaFX shell; MySQL 8.4 Compose service; Flyway schema baseline; health endpoint; non-blocking desktop health check; GitHub Actions build.

## Excluded
Production authentication/MFA; full RBAC; business workflows; production deployment; full offline support; production accounting/payroll/regulatory integrations.

## Acceptance criteria
- JDK 25 and Maven 3.9.9+ build all modules.
- MySQL Compose service becomes healthy.
- Backend starts and Flyway applies migrations.
- GET /api/v1/system/health returns HTTP 200.
- JavaFX launches on Windows.
- Desktop health check does not freeze UI.
- Tests pass and CI is green.
- No secrets committed.
- Documentation reflects tested behavior and limitations.

## Execution
Verify prerequisites; start MySQL; build reactor; start backend; verify migration and health; launch desktop; test connection; run CI; fix issues; open PR to main with evidence.

## Evidence
Build output, test summary, CI run, desktop screenshot, health response and migration result.
