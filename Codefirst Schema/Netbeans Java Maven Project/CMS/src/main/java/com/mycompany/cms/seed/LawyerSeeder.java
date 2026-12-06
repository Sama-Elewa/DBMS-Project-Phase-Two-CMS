package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Lawyer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LawyerSeeder {

    private LawyerSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            entityManager.persist(new Lawyer(
                    "EG-LAW-814",
                    "Salma",
                    "Farouk",
                    "+20 115 555 9737",
                    "3 El Obour St., Luxor",
                    "Civil Litigation"
            ));

            entityManager.persist(new Lawyer(
                    "EG-LAW-927",
                    "Tarek",
                    "Fawzy",
                    "+20 125 557 5295",
                    "22 El Galaa St., Ismailia",
                    "Criminal Law"
            ));

            transaction.commit();
            System.out.println("Seeded Lawyer records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
