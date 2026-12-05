
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CaseWitness;
import com.mycompany.cms.entity.CourtCase;
import com.mycompany.cms.entity.Witness;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class CaseWitnessSeeder {

    private CaseWitnessSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            CourtCase case1 = entityManager.find(CourtCase.class, 1);
            CourtCase case2 = entityManager.find(CourtCase.class, 2);

            Witness witness1 = entityManager.find(Witness.class, "2-980101-12-3456-7");
            Witness witness2 = entityManager.find(Witness.class, "2-950505-76-5432-1");

            if (case1 != null && witness1 != null) {
                entityManager.persist(new CaseWitness(case1, witness1, "Eyewitness"));
            }
            if (case2 != null && witness2 != null) {
                entityManager.persist(new CaseWitness(case2, witness2, "Expert Witness"));
            }

            transaction.commit();
            System.out.println("Seeded CaseWitness records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}