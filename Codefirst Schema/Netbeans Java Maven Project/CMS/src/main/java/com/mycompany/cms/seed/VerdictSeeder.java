
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Verdict;
import com.mycompany.cms.entity.Courtcase;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;

public class VerdictSeeder {

    public static void seed(EntityManager entityManager) {

        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            // Find the first Case
            Courtcase case1 = entityManager.find(Courtcase.class, 1001);

            if (case1 == null) {
                throw new IllegalStateException(
                    "Court Case with number 1001 was not found."
                );
            }

            // Find the second Case
            Courtcase case2 = entityManager.find(Courtcase.class, 1002);

            if (case2 == null) {
                throw new IllegalStateException(
                    "Court Case with number 1002 was not found."
                );
            }

            // Create Verdict 1 if it does not already exist
            if (entityManager.find(Verdict.class, 1) == null) {

                Verdict verdict1 = new Verdict();

                verdict1.setVerdictId(1);
                verdict1.setVerdictDate(
                    LocalDate.of(2026, 5, 10)
                );
                verdict1.setDecision(
                    "The court ruled in favor of the plaintiff."
                );
                verdict1.setCourtcase(case1);

                entityManager.persist(verdict1);
            }

            // Create Verdict 2 if it does not already exist
            if (entityManager.find(Verdict.class, 2) == null) {

                Verdict verdict2 = new Verdict();

                verdict2.setVerdictId(2);
                verdict2.setVerdictDate(
                    LocalDate.of(2026, 6, 15)
                );
                verdict2.setDecision(
                    "The court dismissed the case."
                );
                verdict2.setCourtcase(case2);

                entityManager.persist(verdict2);
            }

            transaction.commit();

            System.out.println("Verdicts seeded successfully.");

        } catch (RuntimeException exception) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw exception;
        }
    }
}
