# Development Setup

## Prerequisites
- Git
- JDK 25 (Temurin recommended)
- Maven 3.9.9+
- Docker Desktop and Docker Compose
- JavaFX-capable IDE
- Windows 10/11 for first packaging target

Verify with java -version, mvn -version, docker --version and docker compose version.

## Clone
git clone https://github.com/dev-gilbert/ERP.git
cd ERP
git checkout phase-1-foundation
Copy .env.example to .env and set unique local MYSQL_PASSWORD and MYSQL_ROOT_PASSWORD values. Never commit .env.

## Start MySQL
docker compose --env-file .env -f infrastructure/compose.yaml up -d
docker compose --env-file .env -f infrastructure/compose.yaml ps
Wait for healthy status.

## Build all modules
mvn -B -ntp clean verify

## Start backend (PowerShell)
$env:ERP_DB_USERNAME = "erp_app"
$env:ERP_DB_PASSWORD = "<MYSQL_PASSWORD from .env>"
mvn -pl erp-backend spring-boot:run

Check http://localhost:8080/api/v1/system/health. A healthy local response has status UP.

## Start JavaFX desktop (second terminal)
First install the shared contracts artifact into your local Maven repository:
mvn -pl erp-contracts install

Then launch the desktop module:
mvn -pl erp-desktop javafx:run

Click Check backend connection. It should display the backend health response. The health request runs on a background task and should not freeze the UI.

## Stop
docker compose --env-file .env -f infrastructure/compose.yaml down
This preserves the named volume. The down -v option deletes local database data and must never be used against production.

## Troubleshooting
Port 3306 or 8080 conflict: change local port configuration. Database auth failure: compare backend variables with .env. JavaFX native issue: use JDK and OS architecture that match. Dependency issue: retry Maven with -U and inspect the first failure.

## Important limitation
This is a developer setup, not production deployment. The desktop client currently defaults to localhost and has no production sign-in or tenant selection yet.
