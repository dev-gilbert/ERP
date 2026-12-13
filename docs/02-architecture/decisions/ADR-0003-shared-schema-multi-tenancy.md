# ADR-0003: Shared-Schema Multi-Tenancy

Status: Accepted. Date: 2026-12-14.

Context: Multiple independent companies use one hosted ERP without sharing business records.

Decision: One MySQL database and shared schema. Tenant-owned rows carry company_id. Backend tenant context comes from authenticated membership. Use composite unique keys and foreign keys for tenant-owned relationships.

Consequences: Lower operational overhead; tenant isolation is a critical security invariant; tenant-scoped queries and authorization tests are mandatory; support access is explicitly privileged and audited.
