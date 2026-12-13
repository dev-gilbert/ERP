# Local Environment and Configuration

## Configuration
Backend configuration is read from Spring YAML and environment variables. Supported initial variables: ERP_DB_URL, ERP_DB_USERNAME, ERP_DB_PASSWORD and SERVER_PORT.

Compose reads MYSQL_DATABASE, MYSQL_USER, MYSQL_PASSWORD, MYSQL_ROOT_PASSWORD and MYSQL_PORT.

## Ports
MySQL: 3306. Spring Boot: 8080.

## Secrets and data
Use synthetic test companies and records. Do not store real employee, payroll, customer or financial data in local development. Never commit .env or production credentials.
