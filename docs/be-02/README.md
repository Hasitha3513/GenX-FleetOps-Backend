# BE-02 · PostgreSQL installation and recovery

**Local result — Fresh install, synthetic upgrade and restore passed on PostgreSQL 18.7.** No customer database was read or modified. A real upgrade still needs an authorized, sanitized copy with its actual Flyway history. The [BE-01 audit](../be-01/README.md) describes the earlier failures and the separate access, authentication and cache risks.

## How startup works

- [B20260220](../../src/main/java/db/migration/B20260220__initial_schema.java) runs on a new database before the 43 existing V migrations. It executes [schema.sql](../../src/main/resources/schema.sql) and [ENUMSDATA.sql](../../src/main/resources/ENUMSDATA.sql) in one Flyway transaction. This keeps one source for tables and reference data. The version precedes the first historical migration so the original scripts still create their views, navigation entries and constraints.
- Treat both SQL files and the baseline class as immutable after adoption. The checksum covers the UTF-8 scripts with normalized line endings. Use new V migrations for subsequent changes. Do not replay the scripts manually or turn on parallel Spring SQL initialization.
- An existing Flyway-managed installation skips this baseline. No historical V file was changed. No forward data fix was applied to existing customers. Missing or customized lookup values in an existing installation require separate reconciliation. A populated schema without history must stop for review. Do not enable automatic baselining, clean history or run repair to suppress a mismatch.
- New databases get the supplier sequence before its default, the required transitional columns, compatible ownership and wheel codes, and the employee navigation parent. Constraint names match later migrations to avoid duplicate indexes and foreign keys. Overlapping scope codes preserve the original rows.
- The expiry view uses current documents grouped by vehicle and company. The earliest current expiry drives each 30-day alert. Vehicles without current documents have no inferred company. Vehicle code, permit and tax fields are null because this schema has no authoritative source for them. Existing installations keep their views.

## Checks before an existing deployment

1. Confirm the target, server version, current schema and migration role. The baseline requires PostgreSQL extensions pgcrypto, pg_trgm, btree_gist and plpgsql. Verify provisioning privileges on a separate instance. Keep bootstrap account creation disabled for rehearsals.
2. Take a consistent backup before changes. Run [preflight.sql](preflight.sql) using a read-only connection on the restored copy. Compare applied versions and checksums with the release files. Review any missing, edited, failed or out-of-order migrations explicitly. The pre-existing missing-migration ignore setting remains unchanged.
3. Review pending scripts before allowing startup. Early versions remove employee NIC and vehicle type fields, and change category ownership. V20260301_6 can assign suppliers with missing ownership to the first active company. V20260301_10 converts supplier identifiers to company identifiers. Preserve historical values and resolve ambiguous mappings with the data owner first. Pause if data provenance is unknown.
4. Verify two-company separation, account/session state, vehicle and supplier IDs, QR links, registration histories, open periods and monetary totals by company. Reconcile any unexpected changes. Confirm all sequences can generate new unique values before enabling writes.
5. Keep traffic off a candidate installation until validation, application startup and business checks pass. Do not point a rehearsal at production or share production Redis or external integrations.

## Recovery rehearsal

Use protected libpq service settings and unique disposable targets. The following commands assume a new empty restore database. The source service must have read access to all application data. Protect the dump as sensitive data.

```sh
set -eu
umask 077
pg_dump --format=custom --file="$BACKUP" --dbname="service=$SOURCE_SERVICE"
pg_restore --list "$BACKUP" >/dev/null
pg_restore --exit-on-error --single-transaction --dbname="service=$EMPTY_RESTORE_SERVICE" "$BACKUP"
psql -X --set=ON_ERROR_STOP=1 --dbname="service=$EMPTY_RESTORE_SERVICE" --file=docs/be-02/preflight.sql
```

Preserve cluster roles, extension availability and configuration separately. Check restored data and sequence positions before booting an application. For rollback, use the matching previous application with a separate verified pre-change restore. Reconcile writes since the backup before any cutover. Never overwrite the only copy. A logical backup alone does not guarantee point-in-time recovery.

## Verification record

- Java 21 and Maven 3.9.12, isolated offline build. [DatabaseMigrationTest](../../src/test/java/genxsolution/vms/vmsbackend/DatabaseMigrationTest.java) uses two new disposable databases on loopback. The [CI workflow](../../.github/workflows/ci.yml) provisions them in a temporary container. For a local equivalent use a disposable cluster with role `beaudit`, empty databases `vms_migration_test` and `vms_legacy_test`, and environment variables `VMS_TEST_PG_PORT` and `VMS_TEST_PG_PASSWORD`. Run `sh ./mvnw -B clean verify`. Without the port, the PostgreSQL tests are skipped. Hosted CI was not run.
- The packaged JAR started against an empty database with one JDBC baseline and 43 SQL migrations. A repeat applied zero. The same JAR refused a nonempty database without Flyway history and preserved its sentinel table and row.
- The automated legacy rehearsal created 40 SQL migration records through 20260303.2 without a JDBC baseline. It retained a synthetic company and supplier, applied the remaining versions through 20260304.3, validated history and applied zero on repeat. The fixture derives its starting tables from repository SQL and cannot represent every historic installation.
- A separate upgrade rehearsal compared synthetic companies, suppliers, vehicle records, costs, existing history checksums and supplier numbering. Two cost entries totaled 246.90 before and after. The previous backup was restored to a separate target and compared. Two synthetic company scopes on one vehicle produced separate PUC alert states for 10 and 50 days. A superseded document did not override the current one.
- Fresh and upgraded custom-format backups were restored into separate databases. Comparisons covered all 208 public tables including Flyway history, 115 sequences, four views and 1,599 catalog constraints. Data and sequence positions matched. PostgreSQL rendered 25 array casts and three view aliases differently after restore. Only those textual differences were normalized. A restored application restart made no further changes.
