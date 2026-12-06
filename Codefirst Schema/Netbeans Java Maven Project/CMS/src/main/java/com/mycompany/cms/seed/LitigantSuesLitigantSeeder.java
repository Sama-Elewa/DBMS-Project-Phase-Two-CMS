package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CourtCase;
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

            Litigant plaintiff1 = entityManager.find(Litigant.class, 1);
            Litigant defendant2 = entityManager.find(Litigant.class, 2);
            CourtCase case101 = entityManager.find(CourtCase.class, 101);

            Litigant plaintiff3 = entityManager.find(Litigant.class, 3);
            Litigant defendant4 = entityManager.find(Litigant.class, 4);
            CourtCase case201 = entityManager.find(CourtCase.class, 201);

            if (plaintiff1 == null || defendant2 == null || case101 == null
                    || plaintiff3 == null || defendant4 == null || case201 == null) {
                throw new IllegalStateException(
                        "Required litigant or court case records are missing."
                );
            }

            entityManager.persist(new LitigantSuesLitigant(
                    plaintiff1, defendant2, case101
            ));

            entityManager.persist(new LitigantSuesLitigant(
                    plaintiff3, defendant4, case201
            ));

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
