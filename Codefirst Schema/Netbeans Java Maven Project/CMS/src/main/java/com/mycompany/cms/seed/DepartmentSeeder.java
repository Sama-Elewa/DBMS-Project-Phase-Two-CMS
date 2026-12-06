package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.entity.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class DepartmentSeeder {

    private DepartmentSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Court court1 = entityManager.find(Court.class, 1);
            Court court2 = entityManager.find(Court.class, 2);

            if (court1 == null || court2 == null) {
                throw new IllegalStateException(
                        "Courts with IDs 1 and 2 must exist before seeding departments."
                );
            }

            entityManager.persist(new Department(court1, 10, "Court Administration"));
            entityManager.persist(new Department(court1, 11, "Case Filing and Records"));
            entityManager.persist(new Department(court1, 12, "Clerical and Courtroom Support"));
            entityManager.persist(new Department(court1, 13, "Security"));

            entityManager.persist(new Department(court2, 10, "Court Administration"));
            entityManager.persist(new Department(court2, 11, "Case Filing and Records"));
            entityManager.persist(new Department(court2, 12, "Clerical and Courtroom Support"));
            entityManager.persist(new Department(court2, 13, "Security"));

            transaction.commit();
            System.out.println("Seeded eight Department records successfully.");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}
