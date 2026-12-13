# ADR-0001: Java Enterprise Stack

Status: Accepted. Date: 2026-12-14.

Context: Desktop-first ERP requiring a mature enterprise ecosystem, strong typing and relational persistence.

Decision: Java 25 LTS, JavaFX 25, Spring Boot 3.5.x, MySQL 8.4 LTS, Hibernate/Spring Data JPA, Flyway and Maven. Pin compatible patch versions and upgrade through reviewed dependency changes.

Consequences: One primary language across desktop and backend; mature Spring ecosystem; native desktop packaging; dependency compatibility verified in CI.
