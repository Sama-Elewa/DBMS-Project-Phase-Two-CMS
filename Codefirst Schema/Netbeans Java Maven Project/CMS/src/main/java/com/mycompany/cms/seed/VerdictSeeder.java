package com.mycompany.cms.seed;
import com.mycompany.cms.entity.CourtCase;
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

            CourtCase case101 = entityManager.find(CourtCase.class, 101);
            CourtCase case201 = entityManager.find(CourtCase.class, 201);

            seedVerdict(
                entityManager,
                1,
                LocalDate.of(2026, 11, 28),
                "Civil claim dismissed due to insufficient evidence",
                case101
            );

            seedVerdict(
                entityManager,
                2,
                LocalDate.of(2026, 12, 2),
                "Appeal rejected; original judgment upheld",
                case201
            );

            transaction.commit();
            System.out.println("Verdict seeding completed.");

        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void seedVerdict(
        EntityManager entityManager,
        Integer verdictId,
        LocalDate verdictDate,
        String decision,
        CourtCase courtCase
    ) {
        if (courtCase == null) {
            System.out.println(
                "Skipping verdict " + verdictId + ": court case not found."
            );
            return;
        }

        boolean verdictIdExists =
            entityManager.find(Verdict.class, verdictId) != null;

        boolean caseAlreadyHasVerdict =
            entityManager.createQuery(
                    "SELECT COUNT(v) FROM Verdict v WHERE v.courtCase = :courtCase",
                    Long.class
                )
                .setParameter("courtCase", courtCase)
                .getSingleResult() > 0;

        if (verdictIdExists || caseAlreadyHasVerdict) {
            return;
        }

        Verdict verdict = new Verdict(
            verdictId,
            verdictDate,
            decision,
            courtCase
        );

        entityManager.persist(verdict);
    }
}