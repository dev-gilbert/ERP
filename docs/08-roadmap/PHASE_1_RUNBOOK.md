# Phase 1 Runbook

1. Install JDK 25, Maven 3.9.9+, Git and Docker Desktop.
2. Clone the repository and checkout phase-1-foundation.
3. Copy .env.example to .env and set local-only passwords.
4. Start MySQL using the Compose command in DEVELOPMENT_SETUP.md.
5. Confirm the MySQL container is healthy.
6. Set ERP_DB_USERNAME and ERP_DB_PASSWORD in the backend terminal.
7. Run the backend with Maven. Confirm Flyway applies V1.
8. Request the system health endpoint and confirm HTTP 200.
9. Start the JavaFX client in another terminal.
10. Click Check backend connection and confirm connected status.
11. Run mvn clean verify.
12. Review GitHub Actions CI.
13. Capture evidence and open the pull request.

Do not use production credentials or data. Do not expose local MySQL publicly. Phase 1 is a development foundation, not a production release.
