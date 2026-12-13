# REST API Standards

Base path: /api/v1. Use JSON and HTTPS outside local development. Backend owns authorization, calculations, identifiers and lifecycle transitions.

Use plural resources and HTTP semantics. Examples: GET /api/v1/products, POST /api/v1/products, GET /api/v1/products/{id}, POST /api/v1/invoices/{id}/post. Posting and approval are explicit actions, not arbitrary status edits.

Status conventions: 200 read/update; 201 create; 202 asynchronous acceptance; 204 no body; 400 invalid request; 401 unauthenticated; 403 unauthorized; 404 not found or not visible in tenant; 409 state/concurrency conflict; 422 business rule violation; 429 rate limit; 500 unexpected failure.

Errors use a stable machine-readable code, safe message, optional field details, timestamp and correlation ID. Never expose stack traces or SQL errors.

List endpoints use bounded pagination, stable sorting and allowlisted filters. Apply tenant scope before filters. Sensitive create/post/payment operations require tenant-scoped idempotency keys. Use optimistic concurrency where suitable.

Document endpoints in OpenAPI. Do not expose persistence entities. Breaking changes require a version or migration plan.
