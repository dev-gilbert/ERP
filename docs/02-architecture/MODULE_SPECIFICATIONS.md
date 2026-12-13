# Module Specifications

This document defines ownership boundaries. Detailed use cases, state machines, permissions and acceptance tests are refined before each module enters implementation.

## Platform foundation
Owns configuration, correlation IDs, error handling, audit infrastructure, file metadata, idempotency, notification abstractions and health/metrics.

## Identity and access
Owns user accounts, credentials, MFA, sessions, company memberships, roles, permissions and scoped authorization. Must resolve tenant context from authenticated membership.

## Organization
Owns companies, branches, departments, fiscal years, business settings, currencies, numbering sequences and organizational policies.

## Inventory
Owns products, categories, units, warehouses, locations, stock ledger, balances, reservations, transfers, adjustments and valuation. Every quantity change has a source document and auditable movement.

## Procurement
Owns suppliers, purchase requests, approval, purchase orders, receipts, supplier invoices and supplier payments. Receiving goods creates inventory movements through an application-service contract.

## Sales and CRM
Owns customers, contacts, quotations, sales orders, invoices, credit notes, returns and customer payments. Invoice posting coordinates inventory and accounting through explicit application services.

## Accounting
Owns chart of accounts, fiscal periods, journal entries, journal lines, posting rules, receivables/payables ledgers, bank reconciliation and financial statements. Posted entries are immutable and balanced.

## Human resources
Owns employees, contracts, departments, attendance, leave and employee documents. Sensitive HR data is restricted by permissions and audit.

## Payroll
Owns payroll calendars, components, calculations, payroll runs, approvals and payslips. Statutory rules are versioned by jurisdiction and effective date; payroll calculations require domain review before release.

## Workflow and notifications
Owns approval definitions, requests, decisions, task notifications and delivery status. It does not own the business document being approved.

## Reporting
Owns report definitions, query/read models, exports and dashboard aggregation. Every report is tenant- and permission-scoped and must reconcile to authoritative records.

## Integrations
Owns external adapters, credentials references, inbound webhooks, outbound delivery, retries and reconciliation. External calls use idempotency and an outbox where required.

## Cross-module rules
Modules do not write directly to another module's tables. Cross-domain operations call a published application service or consume a defined event. A single MySQL transaction may span modules only through an orchestrating application service with a clear consistency boundary.
