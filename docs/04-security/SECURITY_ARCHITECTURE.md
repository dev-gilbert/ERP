# Security Architecture

Confidentiality, integrity, availability, tenant isolation and accountability are mandatory.

## Identity
Planned: Argon2id password hashing; short-lived access tokens; rotating revocable refresh tokens; TOTP MFA and protected recovery codes; secure reset; rate limiting; session revocation. Phase 1 does not implement production authentication. The health endpoint is not a secured business API.

## Authorization
RBAC with permission identifiers and platform, company, branch and warehouse scopes. Every backend request authorizes actor, company, resource and operation. UI visibility is not an authorization boundary.

## Tenant isolation
Resolve company context from authenticated membership. Scope every tenant-owned query, mutation, export, report and attachment download. Use composite foreign keys. Test cross-tenant access. Audit privileged support access.

## Application and infrastructure
TLS remotely; MySQL private network and least-privilege account; secrets outside Git; validate input; rate-limit authentication; protect attachments; patch dependencies; encrypt backups; separate environment credentials and data.

## Audit
Record actor, company, action, entity, timestamp, outcome and correlation ID. Never log passwords, tokens or unnecessary sensitive payloads. Protect audit history from ordinary user modification.

## Production gate
No production release before authentication, authorization, tenant-isolation tests, threat review, dependency checks, backup/restore verification and monitoring.
