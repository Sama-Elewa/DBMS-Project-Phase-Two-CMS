package com.mycompany.cms;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.output.MigrateResult;

public final class FlywayMigrationRunner {
    private FlywayMigrationRunner() {
    }

    public static void runMigrations(String databaseUrl, String databaseUser, String databasePassword) {
        Flyway flyway = Flyway.configure().dataSource(databaseUrl, databaseUser, databasePassword).locations("classpath:db/migration").load();

        System.out.println();
        System.out.println("Starting Flyway migrations...");
        System.out.println("Database: " + databaseUrl);

        MigrateResult result = flyway.migrate();

        System.out.println("Flyway migrations executed: " + result.migrationsExecuted);

        System.out.println("Flyway target schema version: " + result.targetSchemaVersion);

        System.out.println("FLYWAY MIGRATION PASSED.");
        System.out.println();
    }
}
