
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CaseLawyer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CaseLawyerSeeder {

    public static void seed(EntityManager entityManager) {

        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            // Case 1 - Lawyer 1
            addCaseLawyer(entityManager, 1001, "LAW1001");

            // Case 1 - Lawyer 2
            addCaseLawyer(entityManager, 1001, "LAW1002");

            // Case 2 - Lawyer 1
            addCaseLawyer(entityManager, 1002, "LAW1001");

            transaction.commit();

            System.out.println("Case-Lawyer relationships seeded successfully.");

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
            String licenseNumber) {

        CaseLawyer.CaseLawyerId id =
                new CaseLawyer.CaseLawyerId(caseNumber, licenseNumber);

        CaseLawyer existing = entityManager.find(CaseLawyer.class, id);

        if (existing == null) {

            CaseLawyer caseLawyer =
                    new CaseLawyer(caseNumber, licenseNumber);

            entityManager.persist(caseLawyer);
        }
    }
}
