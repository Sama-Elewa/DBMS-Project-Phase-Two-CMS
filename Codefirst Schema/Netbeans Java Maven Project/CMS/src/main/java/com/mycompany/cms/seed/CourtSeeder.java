package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Court;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class CourtSeeder {
    private CourtSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            entityManager.persist(new Court(1, "Cairo Civil Court", "26 July Street", "Cairo", "Civil"));
            entityManager.persist(new Court(2, "Giza Criminal Court", "Tahrir Street", "Giza", "Criminal"));

            transaction.commit();
            System.out.println("Seeded two Court records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
