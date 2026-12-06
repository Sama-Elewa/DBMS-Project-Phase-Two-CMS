package com.mycompany.cms.seed;

import com.mycompany.cms.entity.LegalProfessional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LegalProfessionalSeeder {

    private LegalProfessionalSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            entityManager.persist(new LegalProfessional(
                    4827, "Bassem", "Kamal", "Judge", "EG1-002-999"
            ));

            entityManager.persist(new LegalProfessional(
                    1639, "Heba", "Riad", "Prosecutor", "EG2-900-342"
            ));

            entityManager.persist(new LegalProfessional(
                    7054, "Mona", "Galal", "Judge", "EG1-033-951"
            ));

            entityManager.persist(new LegalProfessional(
                    2916, "Sherif", "Ezzat", "Prosecutor", "EG2-052-300"
            ));

            transaction.commit();
            System.out.println("Seeded LegalProfessional records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
