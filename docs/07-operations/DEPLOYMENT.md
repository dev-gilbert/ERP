# Deployment and Operations

## Target
Linux host or managed compute for Spring Boot; Nginx or equivalent TLS reverse proxy; MySQL 8.4 on private network or managed database; private object storage for attachments; centralized logs/metrics; encrypted off-host backups.

## Network
Public clients reach only HTTPS proxy. Backend reaches MySQL privately. MySQL is never exposed publicly. Admin access is restricted.

## Environments
Development, staging and production have separate databases, credentials, secrets and storage. Never copy production data into development without approved anonymization.

## Release
Build immutable artifact; run tests and dependency checks; back up database; review migrations; deploy staging; smoke test; obtain approval; deploy controlled production rollout; verify health and critical workflows; monitor and retain rollback artifacts.

## Recovery
Define RPO and RTO. Automate encrypted backups, retention and restore drills. A backup never restored is not a verified recovery plan.

The repository Compose file is for local development only, not production.
