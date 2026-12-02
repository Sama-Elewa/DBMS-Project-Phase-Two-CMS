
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
                    "2-980101-12-3456-7",
                    "Layla Hassan",
                    "15 Nasr Road, Cairo",
                    "+20 101 112 2334",
                    "None",
                    "Moderate income",
                    "Stable",
                    "Accountant"
            ));

            entityManager.persist(new Witness(
                    "2-950505-76-5432-1",
                    "Karim Mahmoud",
                    "8 Dokki Street, Giza",
                    "+20 112 233 4455",
                    "None",
                    "Moderate income",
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