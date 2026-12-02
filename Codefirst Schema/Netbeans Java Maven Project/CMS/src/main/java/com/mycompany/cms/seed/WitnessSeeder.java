
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Witness;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class WitnessSeeder {

    private WitnessSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            entityManager.persist(new Witness(
                    "29801011234567",
                    "Layla Hassan",
                    "15 Nasr Road, Cairo",
                    "01011122334",
                    "Clean",
                    "Stable",
                    "Stable",
                    "Accountant"
            ));

            entityManager.persist(new Witness(
                    "29505057654321",
                    "Karim Mahmoud",
                    "8 Dokki Street, Giza",
                    "01122334455",
                    "Clean",
                    "Moderate",
                    "Stable",
                    "Engineer"
            ));

            transaction.commit();
            System.out.println("Seeded two Witness records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}