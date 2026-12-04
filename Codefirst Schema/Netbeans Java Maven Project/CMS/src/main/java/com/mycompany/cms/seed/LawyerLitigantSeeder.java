package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Lawyer;
import com.mycompany.cms.entity.LawyerLitigant;
import com.mycompany.cms.entity.Litigant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LawyerLitigantSeeder {

    private LawyerLitigantSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Lawyer lawyer1 = entityManager.find(Lawyer.class, "LAW-5001");
            Litigant litigant1 = entityManager.find(Litigant.class, 1);

            if (lawyer1 != null && litigant1 != null) {
                entityManager.persist(new LawyerLitigant(
                        lawyer1,
                        litigant1,
                        "Primary Counsel"
                ));
            }

            transaction.commit();
            System.out.println("Seeded LawyerLitigant records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}