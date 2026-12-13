# Contributing

Create a focused branch from main. Read relevant product and architecture documentation. Keep changes scoped. Add/update tests. Update docs and ADRs when behavior or architecture changes. Run mvn clean verify. Open a PR with context, test evidence, risks and UI screenshots where relevant.

PRs must identify affected modules and migrations, security/tenant implications, test commands/results and configuration changes. Never include secrets or production data.

Migrations are forward-only once applied to a shared environment. Do not edit applied migrations; add a new migration and document recovery considerations.

Review correctness, integrity, tenant boundaries, authorization, transaction boundaries, tests, maintainability and documentation.
