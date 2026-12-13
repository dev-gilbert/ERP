# ADR-0002: Centralized Modular Monolith

Status: Accepted. Date: 2026-12-14.

Context: ERP workflows are interconnected and require consistency across inventory, sales, procurement and accounting.

Decision: Deploy one Spring Boot modular monolith centrally. Keep domains internally isolated with explicit interfaces. Do not start with microservices.

Consequences: Local ACID transactions can coordinate postings; operational complexity remains manageable; module boundaries must be enforced by conventions, tests and review.
