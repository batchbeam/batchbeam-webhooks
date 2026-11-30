# Developing batchbeam-webhooks

## Prerequisites

- Java 25
- Maven 3.9+
- Docker (for Testcontainers)
- batchbeam-api running and DB migrated
- Stripe CLI (for local webhook forwarding)

## GitHub Packages token

`batchbeam-common` is published to GitHub Packages, which needs a token even for public packages. Create a classic
personal access token with the `read:packages` scope (GitHub → Settings → Developer settings → Personal access
tokens), then build with the repo's `settings.xml`:

```bash
export GITHUB_TOKEN=<your token>
./mvnw -s settings.xml verify
```

## Environment variables

```bash
# PostgreSQL
PGHOST=
PGPORT=5432
PGDATABASE=railway
PGUSER=postgres
PGPASSWORD=

# Stripe
STRIPE_WEBHOOK_SECRET=

# Resend
RESEND_WEBHOOK_SECRET=
```

## Running locally

```bash
./mvnw spring-boot:run
```

Webhooks service starts on `http://localhost:8082`.

To forward Stripe events locally:

```bash
stripe listen --forward-to localhost:8082/api/v1/webhooks/stripe
```

Note: Run batchbeam-api first so Flyway migrations have run. Webhooks service has Flyway disabled.

## Running tests

```bash
./mvnw verify -Dgroups='!local'
```

## Architecture

See [ARCHITECTURE.md](https://github.com/batchbeam/.github/blob/main/ARCHITECTURE.md).

## Database schema

See [DATABASE.md](https://github.com/batchbeam/.github/blob/main/DATABASE.md).
