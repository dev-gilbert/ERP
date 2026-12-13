# Testing Strategy

Layers: unit tests; MySQL repository integration tests; API validation and authorization tests; desktop tests; multi-company end-to-end tests; operational deployment and recovery tests.

Tooling: JUnit 5, Mockito, Spring Boot Test, MockMvc and Testcontainers with MySQL. Add JavaFX UI automation when desktop workflows mature.

Required invariants:
- Company A cannot read, change, export or infer Company B records.
- Failed multi-step postings roll back all local database effects.
- Journal debits equal credits before posting.
- Duplicate idempotency keys do not duplicate payments or postings.
- Concurrent stock operations cannot violate stock policy.
- Posted journals cannot be edited/deleted through ordinary APIs.
- Financial reports reconcile to posted journal lines.

Every PR compiles all modules and passes automated tests. Production release additionally requires security, isolation, performance, restore and user acceptance evidence.
