# ADR-0004: JavaFX Desktop Client

Status: Accepted. Date: 2026-12-14.

Context: Windows is the first desktop target, with Linux and macOS planned later.

Decision: Use JavaFX. The client communicates only with the versioned Spring Boot REST API over HTTPS and contains no database credentials.

Consequences: UI remains a replaceable API consumer; packaging is platform-specific; long-running work must not block the JavaFX Application Thread.
