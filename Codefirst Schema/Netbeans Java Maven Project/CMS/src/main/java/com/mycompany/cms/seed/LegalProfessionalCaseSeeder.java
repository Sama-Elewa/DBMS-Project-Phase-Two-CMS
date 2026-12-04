package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Courtcase;
import com.mycompany.cms.entity.LegalProfessional;
import com.mycompany.cms.entity.LegalProfessionalCase;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LegalProfessionalCaseSeeder {

private LegalProfessionalCaseSeeder() {
}

public static void seed(EntityManager entityManager) {
    EntityTransaction transaction = entityManager.getTransaction();

    try {
        transaction.begin();

        Courtcase case1 = entityManager.find(Courtcase.class, 1);
        LegalProfessional prof1 = entityManager.find(LegalProfessional.class, 1);

        if (case1 != null && prof1 != null) {
            entityManager.persist(new LegalProfessionalCase(
                    case1,
                    prof1,
                    "Presiding Judge"
            ));
        }

        transaction.commit();
        System.out.println("Seeded LegalProfessionalCase records successfully.");
    } catch (RuntimeException exception) {
        if (transaction.isActive()) {
            transaction.rollback();
        }
        throw exception;
    }
}
}