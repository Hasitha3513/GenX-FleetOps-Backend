# BE-01 · Backend architecture and contract audit

**Decision — Keep the existing application. Release on hold.** Resolve the PostgreSQL baseline first. Review company visibility and sensitive response fields before exposing any new live workflow. This is an audit snapshot, not a migration or release approval.

Backend `main` at `ba9deeb`. Frontend working tree on `feature/fleetops-frontend-hardening` based on `e648f3a`, including local changes. Regenerate the comparison when either reviewed revision changes. Only documentation was added to the backend. Tests ran in disposable copies using synthetic records.

- [Contract matrix](contracts.md) covers 535 distinct method and path shapes with controller links, request parameters, response types and caller locations.
- [Requirement map](requirements.md) assigns 128 A-series requirements, 93 P0 controls, 31 P1 items and four P2 items to proposed delivery phases. These catalogs overlap.

## Findings that determine the next phase

| Priority | Evidence | Next action and acceptance condition |
|---|---|---|
| P0 · Database | Empty PostgreSQL fails at the first migration. The separate schema and seed paths also fail. | BE-02 must demonstrate a fresh setup and an upgrade of a sanitized representative copy. Preserve applied history, IDs and balances. Rehearse restoration. |
| P0 · Company visibility | The synthetic member and company admin each saw both companies on first and repeat reads. CompanyRepository.findAll filters by active status. CompanyService.list caches by activeOnly. | Establish whether users need a shared directory or only their own company. Separate any approved minimal directory from full company records. Apply server scope before caching, then verify cold and warm reads in both account orders. |
| P0 · Identity data | AppUserMapper:10 and UserSessionMapper:10 copy credential-related fields into response DTOs. UserSessionService:18 delegates to findAll. This is source evidence. No real credentials or session records were queried. | BE-03/04 should remove credential material from ordinary records and verify DTO serialization, list/detail scope, logs and exports. Keep session issuance confined to the intended auth contract. |
| P0 · Authentication | AuthService:34–65 contains configured bootstrap defaults and a separate login path. AuthService:95–145 and 219–243 show session reuse, sliding expiry and password updates. | Review bootstrap configuration and require explicit provisioning. Define session rotation, password-change revocation and concurrent-device behavior. Verify company authority for resets and session administration. |
| P0 · Audit and deployment | TransactionAuditService:23–44 writes a local file then the database in one suppressed exception block. A local audit file is tracked. The CI workflow invokes ./mvnw but Git records mode 100644. CD triggers independently on main. | Repair the CI entry point and require successful checks on the promoted revision. Define durable audit behavior during sink failure, retention and restricted access. Do not publish existing audit contents. |
| P1 · Reliability | Company reads produced connection exceptions when Redis was unavailable. A regular member received 400 on admin dashboard configuration while the administrator received 200. | Test the intended cache failure policy in the running Spring context. Distinguish 400 validation, 401 expiry, 403 denial and 5xx infrastructure errors. Ensure an outage does not trigger account sign-out. |
| P1 · Login compatibility | A separate request with a populated IP field returned 400. PostgreSQL reported a varchar to inet mismatch in AuthRepository.createSession:134–141. The VMS form omits this field and login succeeded. | Verify optional IP handling for supported clients, including null. Keep the working VMS request unchanged. |
| P1 · Lists and writes | CompanyController:55–62 loads a list before ListQueryEngine filtering and sorting. Four explicit @Transactional annotations were found, concentrated in registration services. | Verify transaction boundaries on multi-step changes and test rollback. Measure high-volume reads and define pagination before changing list envelopes. An annotation count alone does not prove missing transactions. |

## What was actually exercised

### Build and database

1. Copied the current source, Maven configuration and wrapper to a temporary folder. The project specifies Java 21 and Spring Boot 4.0.2. Used installed Maven 3.9.12, matching the wrapper version, with Java 21 and an offline cache. Ran `mvn -o -B clean verify` in a clean environment with bootstrap and SQL initialization disabled. The original context test passed, one test total. Its H2 profile disables Flyway. The wrapper executable and hosted CI were not verified.
2. A temporary Spring test read RequestMappingHandlerMapping from the running application context. It recorded HTTP verb, route pattern, handler, parameter annotations, Java return type and explicit response status. No test controller was added.
3. On isolated PostgreSQL 18.7, Flyway on an empty database stopped at [V20260221](../../src/main/resources/db/migration/V20260221__drop_employee_nic_number.sql) line 1 because employee did not exist. This establishes that the migrations alone cannot provision this empty database. It does not establish the state of an existing installation.
4. A separate strict [schema.sql](../../src/main/resources/schema.sql) run stopped at line 1954. The view references vehicle.model_id, while the table declares vehicle_model at line 1430. In a fresh diagnostic database, continuing through errors produced 24 SQL errors, including dependents of supplier_code_seq referenced at line 1964 before creation at line 1978. These are not 24 independent defects.
5. [ENUMSDATA.sql](../../src/main/resources/ENUMSDATA.sql) on that incomplete diagnostic schema produced two length errors at statements ending on lines 226 and 741 and a duplicate scope code at 1040. Flyway on this disposable partial schema, experimentally baselined at version 0, validated 43 migration files but stopped at [V20260224_3](../../src/main/resources/db/migration/V20260224_3__expand_vehicle_master_code_lengths.sql) on vehicle_type.type_code. This experiment is not an upgrade procedure. Reconcile the authoritative baseline and the missing-migration ignore setting in application.properties:30 before proposing repairs.

### Synthetic VMS flow

Spring MockMvc used the actual security filter chain, MVC interceptors, services and JDBC against a clone of the partial diagnostic schema. Two generated accounts belonged to separate fixture companies. Redis 8.0.5 was isolated on loopback. The comparison with Redis unavailable used a separate database clone. Both temporary services were stopped. Only the listed operations were observed. No deployed server or real account was used.

| Operation | Regular member | Company admin | Interpretation |
|---|---|---|---|
| POST auth/login in VMS form shape | 200 | 200 | Session token returned |
| GET access/dashboard-configs/effective/me | 200, empty | 200, empty | No populated widget assertions |
| GET organizations/companies, activeOnly=false | 200, two rows | 200, two rows | Repeated reads also returned two rows. Scope decision required. |
| GET access/dashboard-configs | 400 | 200, empty | Member denied with a validation status |
| POST auth/ping and POST auth/logout | 200 each | 200 each | Normal lifecycle |
| Effective dashboard after logout | 401 | 401 | Old session rejected |
| New login, then expired fixture session | 200 then 401 | 200 then 401 | Expiry simulated by changing only the disposable fixture timestamp |

The unauthenticated dashboard request returned 401. The company read without Redis produced a connection exception rather than a database-backed result. These observations do not prove the rest of the database is operational. The separate frontend crud-browser.py test passed with intercepted responses, including a GET-only retry after a failed refresh without repeating a write.

## Contract reconciliation

The VMS service scan found **481** distinct method and path shapes in modules linked from the entry point. **428** matched a registered Spring route. **53** lack an exact match. An imported service may contain unused methods. A handler accepting a generic ID does not necessarily implement a named operation. Aliases, request fields, enum casing, access decisions and response semantics must be checked before claiming compatibility.

| Owner | Unmatched service shapes | Resolution |
|---|---:|---|
| BE-04 | 9 | Role permissions and role-service permissions use composite path IDs on the client. Spring exposes upsert and query-based delete. Reconcile these six operations and the three user-service matrix calls. Verify atomic replacement and denied changes. |
| BE-05 | 7 | Five workshop operations and two open-in-new-tab preference calls. Confirm persistence and per-user defaults. |
| BE-08 | 23 | Three company QR calls, three running-log QR calls, eight fuel-record calls, four location helpers and five transfer operations. Verify a single issue, independent approval and retries before enabling field writes. |
| BE-10 | 14 | Ten running, location and anomaly report operations plus four Excel exports. Confirm scopes, date ranges, pagination and rebuild authority. License and insurance routes exist. |

The admin console additionally expands 12 resources into 60 commands. Five unmatched /fleet/vehicles shapes are separate from the 53. Confirm the intended resource before adding endpoints. Five matched job-position shapes are console-only. The remaining 44 registered routes had no direct caller in this scan. Do not delete them based on this evidence. FleetOps preview remains a separate browser-local entry and must not be treated as a client of all these routes.

## Architecture and sequencing

Keep the Spring MVC application with controller, service, repository and DTO boundaries. PostgreSQL remains authoritative. Use the existing Redis layer for measured read workloads only. The Spring Security chain delegates VMS access decisions to MVC and service code. AccessWebConfig installs SessionAuthInterceptor followed by TransactionAuditInterceptor. The interceptor includes a broad PUT/DELETE admin rule and service checks vary. Review permission decisions per operation before adding endpoints. Detailed organization, access and session findings were reviewed with the standards-advisor agent.

### Planning estimate

Rough engineering effort for one developer familiar with the application, assuming access to an authorized sanitized baseline, representative fixtures and timely product decisions. These are planning ranges, not delivery commitments. External waits and production approval are excluded.

| Work | Engineer days | Exit evidence |
|---|---:|---|
| BE-02 | 4–8 | Fresh install, upgrade and rollback evidence with reconciled history |
| BE-03–04 | 7–14 | Scoped account and session DTOs, identity lifecycle, two-company access and audit tests |
| BE-05 | 4–8 | Live login, scoped directory, preference and dashboard changes, reload and logout |
| BE-06–10 | 25–50 | HR, vehicle, field, workshop and report acceptance tests including the mapped gaps |
| BE-11–16 | 60–120 | Shared preview workflows, inventory, integrations and finance reconciliation. Re-estimate after domain and vendor discovery. |
| BE-17–18 | 10–20 | Full integration, upgrade rehearsal, user acceptance, hosted checks and rollback evidence |

**Next step — BE-02.** Identify the supported PostgreSQL version and trusted schema history, compare the sanitized baseline against migration expectations, then design the smallest forward-compatible repair. Never reset an existing database to reproduce these tests. Current evidence does not cover a customer upgrade, complete browser-to-server integration, concurrent writes, hosted deployment or external devices.
