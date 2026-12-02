package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Courtcase;
import com.mycompany.cms.entity.Verdict;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;

public final class VerdictSeeder {

    private VerdictSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Courtcase case101 = entityManager.find(Courtcase.class, 101);
            Courtcase case201 = entityManager.find(Courtcase.class, 201);

            if (case101 != null && entityManager.find(Verdict.class, 1) == null) {
                Verdict verdict1 = new Verdict();
                verdict1.setVerdictId(1);
                verdict1.setVerdictDate(LocalDate.of(2026, 11, 28));
                verdict1.setDecision(
                    "Civil claim dismissed due to insufficient evidence"
                );
                verdict1.setCourtcase(case101);

                entityManager.persist(verdict1);
            }

            if (case201 != null && entityManager.find(Verdict.class, 2) == null) {
                Verdict verdict2 = new Verdict();
                verdict2.setVerdictId(2);
                verdict2.setVerdictDate(LocalDate.of(2026, 12, 2));
                verdict2.setDecision(
                    "Appeal rejected; original judgment upheld"
                );
                verdict2.setCourtcase(case201);

                entityManager.persist(verdict2);
            }

            transaction.commit();
            System.out.println("Verdict seeding completed.");

        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
