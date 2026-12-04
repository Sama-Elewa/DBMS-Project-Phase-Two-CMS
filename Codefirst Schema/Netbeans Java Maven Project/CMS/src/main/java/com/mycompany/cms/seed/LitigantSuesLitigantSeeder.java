package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Courtcase;
import com.mycompany.cms.entity.Litigant;
import com.mycompany.cms.entity.LitigantSuesLitigant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LitigantSuesLitigantSeeder {

    private LitigantSuesLitigantSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Litigant plaintiff = entityManager.find(Litigant.class, 1);
            Litigant defendant = entityManager.find(Litigant.class, 2);
            Courtcase case1 = entityManager.find(Courtcase.class, 1);

            if (plaintiff != null && defendant != null) {
                entityManager.persist(new LitigantSuesLitigant(
                        plaintiff,
                        defendant,
                        case1,
                        "Contract dispute claim"
                ));
            }

            transaction.commit();
            System.out.println("Seeded LitigantSuesLitigant records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}