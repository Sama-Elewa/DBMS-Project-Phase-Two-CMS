package com.mycompany.cms;


import com.mycompany.cms.seed.CaseWitnessSeeder;
import com.mycompany.cms.seed.CourtRoomSeeder;
import com.mycompany.cms.seed.WitnessSeeder;
import com.mycompany.cms.seed.CourtSeeder;
import com.mycompany.cms.seed.CaseLawyerSeeder;
import com.mycompany.cms.seed.EmployeeSeeder;
import com.mycompany.cms.seed.VerdictSeeder;
import com.mycompany.cms.seed.CourtCaseSeeder;
import com.mycompany.cms.seed.LitigantSeeder;
import com.mycompany.cms.seed.DepartmentSeeder;
import com.mycompany.cms.seed.HearingSeeder;
import com.mycompany.cms.seed.LegalProfessionalSeeder;
import com.mycompany.cms.seed.LegalProfessionalCaseSeeder;
import com.mycompany.cms.seed.LawyerSeeder;
import com.mycompany.cms.seed.LawyerLitigantSeeder;
import com.mycompany.cms.seed.LitigantSuesLitigantSeeder;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.service.CourtService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CMS {
    // CMS stands for Court Management System
    
    public static void main(String[] args) {
        String applicationMode = envOrDefault("CMS_MODE", "flyway"); // create (default), validate, flyway(first bonus)

        String defaultDatabaseUrl;

        if ("flyway".equalsIgnoreCase(applicationMode)) {
            defaultDatabaseUrl = "jdbc:postgresql://localhost:5432/cms_flyway_demo";
        } else {
            defaultDatabaseUrl = "jdbc:postgresql://localhost:5432/cms_hibernate_demo";
        }

        String databaseUrl = envOrDefault("CMS_DB_URL", defaultDatabaseUrl);
        String databaseUser = envOrDefault("CMS_DB_USER", "postgres");
        String databasePassword = System.getenv("CMS_DB_PASSWORD");

        if (databasePassword == null || databasePassword.isBlank()) {
            throw new IllegalStateException(
                    "Set the CMS_DB_PASSWORD environment variable before running CMS.");
        }

        boolean runCrudBonus = Boolean.parseBoolean( // for testing the second bonus, false by default
                envOrDefault("CMS_RUN_CRUD_BONUS", "true") // true (bonus) or false (no bonus)
        );

        String schemaMode;

        switch (applicationMode.toLowerCase()) {
            case "flyway" -> {
                FlywayMigrationRunner.runMigrations(databaseUrl, databaseUser, databasePassword);

                // Flyway created the schema.
                // Hibernate must only verify it.
                schemaMode = "validate";
            }

            case "validate" -> {
                // Does not create, drop, or update anything.
                // Only verify the existing schema.
                schemaMode = "validate";
            }

            case "create" -> {
                // Core code-first demonstration.
                // Hibernate creates the tables.
                schemaMode = "create";
            }

            default -> throw new IllegalArgumentException(
                "Unknown CMS_MODE: " + applicationMode + ". Valid modes are: create, flyway, validate."
            );
        }

        System.out.println("CMS application mode: " + applicationMode);
        System.out.println("Hibernate schema mode: " + schemaMode);
        System.out.println("Database URL: " + databaseUrl);

        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.url", databaseUrl);
        properties.put("jakarta.persistence.jdbc.user", databaseUser);
        properties.put("jakarta.persistence.jdbc.password", databasePassword);
        properties.put("hibernate.hbm2ddl.auto", schemaMode);

        EntityManagerFactory factory = Persistence.createEntityManagerFactory("CmsPU", properties);

        try (EntityManager entityManager = factory.createEntityManager()) {
            // Seed only when Hibernate has just created a fresh schema.
            // Flyway V1 already inserts the two sample courts, so the Flyway mode must not seed them again.
			
            if ("create".equalsIgnoreCase(applicationMode)) {
                // Seeding
                CourtSeeder.seed(entityManager);
                CourtRoomSeeder.seed(entityManager);
                DepartmentSeeder.seed(entityManager);
                CourtCaseSeeder.seed(entityManager);
                WitnessSeeder.seed(entityManager);
                LawyerSeeder.seed(entityManager);
                LitigantSeeder.seed(entityManager);
                LegalProfessionalSeeder.seed(entityManager);

                EmployeeSeeder.seed(entityManager);
                VerdictSeeder.seed(entityManager);
                HearingSeeder.seed(entityManager);
                CaseWitnessSeeder.seed(entityManager);
                CaseLawyerSeeder.seed(entityManager);
                LegalProfessionalCaseSeeder.seed(entityManager);
                LawyerLitigantSeeder.seed(entityManager);
                LitigantSuesLitigantSeeder.seed(entityManager);
				
            }

            if (runCrudBonus) {
                // CRUD stands for Create Read Update Delete
                runCrudBonus(entityManager);
            }

            List<Court> courts = entityManager.createQuery(
                    "SELECT c FROM Court c ORDER BY c.courtId",
                    Court.class
            ).getResultList();

            System.out.println();
            System.out.println("Courts read back from PostgreSQL:");

            for (Court court : courts) {
                System.out.println(court);
            }

            if (courts.size() < 2) {
                throw new IllegalStateException("Expected at least two Court records.");
            }

            System.out.println();

            if ("flyway".equalsIgnoreCase(applicationMode)) {
                System.out.println("FLYWAY AND HIBERNATE VALIDATION PASSED.");
            } else if ("validate".equalsIgnoreCase(applicationMode)) {
                System.out.println("HIBERNATE SCHEMA VALIDATION PASSED.");
            } else {
                System.out.println("HIBERNATE CODE-FIRST DEMO PASSED.");
            }

            System.out.println("COURT DEMO PASSED.");
        } finally {
            factory.close();
        }
    }

    private static void runCrudBonus(EntityManager entityManager) {
        Court existingTemporaryCourt = entityManager.find(Court.class, 99);

        if (existingTemporaryCourt != null) {
            entityManager.getTransaction().begin();
            entityManager.remove(existingTemporaryCourt);
            entityManager.getTransaction().commit();
            entityManager.clear();
        }

        entityManager.getTransaction().begin();

        entityManager.persist(new Court(
                99,
                "Temporary Test Court",
                "Test Address",
                "Cairo",
                "Civil"
        ));

        entityManager.getTransaction().commit();

        System.out.println("Created temporary court with ID 99.");

        CourtService service = new CourtService(entityManager);
        service.updateCourtName(1, "Cairo Civil and Commercial Court");

        // Clear Hibernate's persistence context.
        // The next find must read the stored state again.
        entityManager.clear();

        Court verifiedUpdatedCourt = entityManager.find(Court.class, 1);

        System.out.println("Verified updated court: " + verifiedUpdatedCourt);

        if (verifiedUpdatedCourt == null
                || !"Cairo Civil and Commercial Court".equals(
                        verifiedUpdatedCourt.getCourtName())) {
            throw new IllegalStateException("Court 1 update was not persisted.");
        }

        service.deleteCourt(99);

        // Clear the persistence context again so the deletion is checked against the database.
        entityManager.clear();

        Court deletedCourt = entityManager.find(Court.class, 99);

        System.out.println("Deleted court lookup result: " + deletedCourt);

        if (deletedCourt != null) {
            throw new IllegalStateException("Court 99 should have been deleted.");
        }

        System.out.println("CRUD BONUS DEMO PASSED.");
    }

    private static String envOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
