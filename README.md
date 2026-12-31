# vms-backend

Spring Boot 4 backend using Java 21, PostgreSQL, Flyway and Redis.

See the [database installation, upgrade and recovery guide](docs/be-02/README.md) before first startup or upgrades. Flyway initializes a new database automatically. Do not run the baseline scripts separately.

## Run locally

Configure the environment variables in [application.properties](src/main/resources/application.properties) for a dedicated development database and Redis instance. Confirm the target before startup because Flyway runs pending migrations automatically.

```sh
sh ./mvnw spring-boot:run
```
