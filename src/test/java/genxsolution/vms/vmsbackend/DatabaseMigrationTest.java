package genxsolution.vms.vmsbackend;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

@EnabledIfEnvironmentVariable(named = "VMS_TEST_PG_PORT", matches = "[0-9]+")
class DatabaseMigrationTest {

    private DriverManagerDataSource emptyDatabase(String name) {
        int port = Integer.parseInt(System.getenv("VMS_TEST_PG_PORT"));
        var source = new DriverManagerDataSource(
                "jdbc:postgresql://127.0.0.1:" + port + "/" + name,
                "beaudit", System.getenv("VMS_TEST_PG_PASSWORD"));
        var sql = new JdbcTemplate(source);
        assertEquals(0, sql.queryForObject(
                "SELECT count(*) FROM pg_class WHERE relnamespace = 'public'::regnamespace", Integer.class),
                "Use a new disposable database. This test never clears an existing schema.");

        return source;
    }

    @Test
    void existingSqlHistoryDoesNotReplayTheBaseline(@TempDir Path empty) throws Exception {
        var source = emptyDatabase("vms_legacy_test");
        var sql = new JdbcTemplate(source);

        // Simulate an older installation with only V scripts in its history. Use a fresh
        // fixture database and Flyway's own history writer, never edit history rows.
        Flyway.configure().dataSource(source).locations("filesystem:" + empty).load().migrate();
        for (String file : new String[]{"schema.sql", "ENUMSDATA.sql"}) {
            sql.execute(Files.readString(Path.of("src/main/resources", file)));
        }
        var old = Flyway.configure().dataSource(source).locations("filesystem:src/main/resources/db/migration");
        assertEquals(40, old.target("20260303.2").load().migrate().migrationsExecuted);
        sql.update("""
                INSERT INTO company (company_code, company_name, registration_no, email, phone_primary)
                VALUES ('TEST', 'Fixture', 'test-registration', 'fixture@example.invalid', '000')
                """);
        sql.update("""
                INSERT INTO supplier (company_id, company_code, supplier_name)
                SELECT company_id, company_code, 'Fixture' FROM company WHERE company_code = 'TEST'
                """);
        String snapshot = "SELECT to_jsonb(c)::text AS company, to_jsonb(s)::text AS supplier "
                + "FROM company c JOIN supplier s USING (company_id, company_code)";
        var before = sql.queryForMap(snapshot);

        var flyway = Flyway.configure().dataSource(source).load();
        flyway.migrate();
        flyway.validate();
        assertEquals(0, flyway.migrate().migrationsExecuted);
        assertEquals(before, sql.queryForMap(snapshot));
        assertEquals(1, sql.queryForObject("SELECT count(*) FROM supplier_details_v", Integer.class));
        assertEquals(0, sql.queryForObject("""
                SELECT count(*) FROM flyway_schema_history WHERE type = 'JDBC_BASELINE'
                """, Integer.class));
        assertEquals(1, sql.queryForObject("""
                SELECT count(*) FROM flyway_schema_history WHERE version = '20260304.3' AND success
                """, Integer.class));
    }

    @Test
    void freshDatabaseIncludesLookupsAndViews() {
        var source = emptyDatabase("vms_migration_test");
        var sql = new JdbcTemplate(source);
        var flyway = Flyway.configure().dataSource(source).load();
        flyway.migrate();
        flyway.validate();
        assertEquals(0, flyway.migrate().migrationsExecuted);
        assertEquals(0, sql.queryForObject("SELECT count(*) FROM vehicle_expiry_alerts", Integer.class));
        assertEquals(1, sql.queryForObject("""
                SELECT count(*) FROM flyway_schema_history WHERE type = 'JDBC_BASELINE' AND success
                """, Integer.class));
        assertEquals(8, sql.queryForObject("""
                SELECT count(*) FROM wheel_position WHERE position_code IN ('F','R','T1','T2','D','S','L1','L2')
                """, Integer.class));
        assertEquals(2, sql.queryForObject("""
                SELECT count(*) FROM ownership_type WHERE type_code IN ('CONSIGNMENT','THIRD_PARTY')
                """, Integer.class));
        assertEquals(7, sql.queryForObject("""
                SELECT count(*) FROM data_scope_type WHERE scope_code IN
                    ('GLOBAL','ALL_COMPANIES','COMPANY','BRANCH','DEPARTMENT','SELF','CUSTOM')
                """, Integer.class));
        assertEquals(1, sql.queryForObject("""
                SELECT count(*) FROM system_service child
                JOIN system_service parent ON child.parent_service_id = parent.service_id
                WHERE child.service_path = '/employee-view-details' AND parent.service_code = 'EMPLOYEE_DETAILS'
                """, Integer.class));
        assertEquals(0, sql.queryForObject("""
                SELECT count(*) FROM (
                    SELECT conrelid, pg_get_constraintdef(oid) FROM pg_constraint
                    WHERE connamespace = 'public'::regnamespace AND contype IN ('f','u')
                    GROUP BY 1,2 HAVING count(*) > 1
                ) duplicates
                """, Integer.class));
    }
}
