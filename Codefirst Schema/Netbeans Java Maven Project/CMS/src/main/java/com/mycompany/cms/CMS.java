package com.mycompany.cms;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.seed.CourtSeeder;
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
        String databaseUrl = envOrDefault(
                "CMS_DB_URL",
                "jdbc:postgresql://localhost:5432/cms_hibernate_demo");
        String databaseUser = envOrDefault("CMS_DB_USER", "postgres");
        String databasePassword = System.getenv("CMS_DB_PASSWORD");
        String schemaMode = envOrDefault("CMS_HBM2DDL", "create");

        if (databasePassword == null || databasePassword.isBlank()) {
            throw new IllegalStateException(
                    "Set the CMS_DB_PASSWORD environment variable before running CMS.");
        }

        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.url", databaseUrl);
        properties.put("jakarta.persistence.jdbc.user", databaseUser);
        properties.put("jakarta.persistence.jdbc.password", databasePassword);
        properties.put("hibernate.hbm2ddl.auto", schemaMode);

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("CmsPU", properties);

        try (EntityManager entityManager = factory.createEntityManager()) {
            if ("create".equalsIgnoreCase(schemaMode)) {
                CourtSeeder.seed(entityManager);
            }

            if (Boolean.parseBoolean(envOrDefault("CMS_RUN_CRUD_BONUS", "false"))) {
                runCrudBonus(entityManager);
            }

            List<Court> courts = entityManager.createQuery(
                    "SELECT c FROM Court c ORDER BY c.courtId",
                    Court.class
            ).getResultList();

            System.out.println("\nCourts read back from PostgreSQL:");
            for (Court court : courts) {
                System.out.println(court);
            }

            if (courts.size() < 2) {
                throw new IllegalStateException("Expected at least two Court records.");
            }

            System.out.println("\nCOURT DEMO PASSED.");
        } finally {
            factory.close();
        }
    }

    private static void runCrudBonus(EntityManager entityManager) {
        entityManager.getTransaction().begin();
        entityManager.persist(new Court(99, "Temporary Test Court", "Test Address", "Cairo", "Civil"));
        entityManager.getTransaction().commit();

        CourtService service = new CourtService(entityManager);
        Court updated = service.updateCourtName(1, "Cairo Civil and Commercial Court");
        System.out.println("Updated court: " + updated);

        service.deleteCourt(99);
        Court deletedCourt = entityManager.find(Court.class, 99);
        System.out.println("Deleted court lookup result: " + deletedCourt);

        if (deletedCourt != null) {
            throw new IllegalStateException("Court 99 should have been deleted.");
        }
    }

    private static String envOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
