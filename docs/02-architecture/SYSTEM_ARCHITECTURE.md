# System Architecture

Status: Approved baseline. Style: modular monolith with separate desktop client.

## Runtime topology
JavaFX clients communicate with Spring Boot REST over HTTPS. The backend alone connects to MySQL. Private document storage is accessed through backend-authorized services.

Desktop clients -> TLS reverse proxy -> Spring Boot modular monolith -> MySQL private network.

## Rules
- Desktop clients never connect directly to MySQL.
- Backend modules own business rules and persistence boundaries.
- Cross-module interactions use application services or explicit domain events.
- Avoid microservices and distributed transactions in the initial product.
- External side effects must not run inside long database transactions; introduce outbox/retry patterns when needed.
- Never expose JPA entities as API responses.

## Backend domains
Identity; organization; inventory; procurement; sales; accounting; HR; payroll; workflow; reporting; integration.

Each module owns controllers, application services, domain model, repositories and validation. Shared code is limited to cross-cutting primitives.

## Desktop
Use JavaFX with views, controllers/view models, typed API clients, session state and navigation. Network and report operations run off the JavaFX Application Thread. Handle timeouts, errors, session expiry and safe retries.

## Multi-tenancy
Use a shared MySQL database and schema. Tenant-owned rows carry company_id. Resolve tenant context from authenticated membership, not an untrusted request field. Use composite unique keys and foreign keys to prevent cross-company relationships. Support access is explicitly privileged and audited.

## Integrity
Inventory is movement-led. Accounting is journal-led. Posted journals are immutable. Posting workflows coordinate document, stock and ledger effects in one database transaction where applicable. Use optimistic locking and idempotency for retryable operations.

## Scalability
Start with one backend deployment and one MySQL primary. Add replicas or service extraction only when measured needs justify their operational cost.
