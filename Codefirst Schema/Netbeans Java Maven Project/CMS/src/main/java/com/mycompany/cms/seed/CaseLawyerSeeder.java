package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CaseLawyer;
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
        CaseLawyer.CaseLawyerId id =
            new CaseLawyer.CaseLawyerId(caseNumber, licenseNumber);

        if (entityManager.find(CaseLawyer.class, id) == null) {
            CaseLawyer caseLawyer =
                new CaseLawyer(caseNumber, licenseNumber);

            entityManager.persist(caseLawyer);
        }
    }
}
