# Release Readiness Checklist

## Product
- [ ] Scope and acceptance criteria approved.
- [ ] User workflows validated.
- [ ] Known limitations documented.

## Security
- [ ] Authentication and MFA enabled.
- [ ] Authorization and tenant-isolation tests pass.
- [ ] Secrets managed outside source control.
- [ ] TLS and security headers configured.
- [ ] Dependency checks reviewed.
- [ ] Audit events verified.

## Data
- [ ] Migrations reviewed and tested.
- [ ] Financial invariants verified.
- [ ] Backup and restore drill completed.
- [ ] Retention and privacy requirements reviewed.

## Operations
- [ ] Monitoring and alerting active.
- [ ] Logs contain no secrets or sensitive payloads.
- [ ] Deployment and rollback tested.
- [ ] RPO/RTO approved.
- [ ] Support ownership assigned.

## Desktop
- [ ] Windows installer tested on clean machine.
- [ ] Runtime bundled.
- [ ] Update strategy defined.
- [ ] Linux/macOS builds tested before declaring support.

## Approval
- [ ] CI green.
- [ ] UAT signed off.
- [ ] Security and operations sign-off.
- [ ] Release owner approval.
