package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CaseLawyer;
import com.mycompany.cms.entity.CourtCase;
import com.mycompany.cms.entity.Lawyer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class CaseLawyerSeeder {

    private CaseLawyerSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            addCaseLawyer(entityManager, 101, "EG-LAW-814");
            addCaseLawyer(entityManager, 201, "EG-LAW-927");

            transaction.commit();
            System.out.println(
                "Case-Lawyer relationships seeded successfully."
            );
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void addCaseLawyer(
        EntityManager entityManager,
        int caseNumber,
        String licenseNumber
    ) {
        CourtCase courtCase =
            entityManager.find(CourtCase.class, caseNumber);
        Lawyer lawyer =
            entityManager.find(Lawyer.class, licenseNumber);

        if (courtCase == null) {
            throw new IllegalStateException(
                "CourtCase not found: " + caseNumber
            );
        }
        if (lawyer == null) {
            throw new IllegalStateException(
                "Lawyer not found: " + licenseNumber
            );
        }

        CaseLawyer.CaseLawyerId id =
            new CaseLawyer.CaseLawyerId(caseNumber, licenseNumber);

        if (entityManager.find(CaseLawyer.class, id) == null) {
            entityManager.persist(new CaseLawyer(courtCase, lawyer));
        }
    }
}
