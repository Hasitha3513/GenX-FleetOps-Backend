package db.migration;

import org.flywaydb.core.api.migration.Context;
import org.flywaydb.core.api.migration.baseline.BaselineJavaMigration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.CRC32;

/** Empty databases only. The existing versioned migrations run after this snapshot. */
public class B20260220__initial_schema extends BaselineJavaMigration {
    private static final String[] FILES = {"schema.sql", "ENUMSDATA.sql"};

    private static String sql(String file) {
        try {
            return new ClassPathResource(file).getContentAsString(StandardCharsets.UTF_8)
                    .replace("\r\n", "\n");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Integer getChecksum() {
        CRC32 checksum = new CRC32();
        for (String file : FILES) {
            checksum.update(sql(file).getBytes(StandardCharsets.UTF_8));
        }
        return (int) checksum.getValue();
    }

    @Override
    public void migrate(Context context) throws Exception {
        // Let PostgreSQL parse the function bodies and keep both scripts in Flyway's transaction.
        try (var statement = context.getConnection().createStatement()) {
            for (String file : FILES) {
                statement.execute(sql(file));
            }
        }
    }
}
