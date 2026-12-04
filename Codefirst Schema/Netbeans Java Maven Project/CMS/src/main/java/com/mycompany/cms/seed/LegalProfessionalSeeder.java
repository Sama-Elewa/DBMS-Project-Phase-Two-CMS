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
                "Dr. Tarek Mansour",
                "Judge",
                "JG-1042",
                "01022334455",
                "tarek.mansour@court.eg"
        ));

        entityManager.persist(new LegalProfessional(
                "Nadia Samir",
                "Prosecutor",
                "PR-2088",
                "01155667788",
                "nadia.samir@court.eg"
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