package com.mycompany.cms;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.output.MigrateResult;

public final class FlywayMigrationRunner {
    private FlywayMigrationRunner() {
    }

    public static void runMigrations() {
        String databaseUrl = envOrDefault(
			"CMS_DB_URL",
			"jdbc:postgresql://localhost:5432/cms_flyway_demo"
        );

        String databaseUser = envOrDefault(
			"CMS_DB_USER",
			"postgres"
        );

        String databasePassword = System.getenv("CMS_DB_PASSWORD");

        if (databasePassword == null || databasePassword.isBlank()) {
            throw new IllegalStateException(
                "Set the CMS_DB_PASSWORD environment variable before running Flyway."
            );
        }

        Flyway flyway = Flyway.configure().dataSource(databaseUrl, databaseUser, databasePassword).locations("classpath:db/migration").load();

        MigrateResult result = flyway.migrate();

        System.out.println("Flyway migrations executed: " + result.migrationsExecuted);

        System.out.println("Flyway target schema version: " + result.targetSchemaVersion);
    }

    private static String envOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
