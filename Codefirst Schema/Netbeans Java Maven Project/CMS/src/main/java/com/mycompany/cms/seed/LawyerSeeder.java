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
                    "LAW-5001",
                    "Hossam El-Din Adel",
                    "01099887766",
                    "hossam.adel@lawfirm.eg",
                    "Civil Law"
            ));

            entityManager.persist(new Lawyer(
                    "LAW-5002",
                    "Mona Ibrahim",
                    "01233445566",
                    "mona.ibrahim@lawfirm.eg",
                    "Commercial Law"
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