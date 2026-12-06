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

            CourtCase case101 = entityManager.find(CourtCase.class, 101);
            CourtCase case201 = entityManager.find(CourtCase.class, 201);

            Witness witness1 = entityManager.find(
                    Witness.class, "2-980101-12-3456-7"
            );
            Witness witness2 = entityManager.find(
                    Witness.class, "2-950505-76-5432-1"
            );

            if (case101 == null || case201 == null
                    || witness1 == null || witness2 == null) {
                throw new IllegalStateException(
                        "Cannot seed CaseWitness records: a required case or witness was not found."
                );
            }

            entityManager.persist(new CaseWitness(
                    case101, witness1, "Eyewitness"
            ));

            entityManager.persist(new CaseWitness(
                    case201, witness2, "Expert Witness"
            ));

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
