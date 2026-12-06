package com.mycompany.cms.seed;
import com.mycompany.cms.entity.CourtCase;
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

            int seeded = 0;

            // Matches the legal_professional_case rows in the SQL file:
            seeded += seedLink(entityManager, 4827, 101) ? 1 : 0;
            seeded += seedLink(entityManager, 1639, 101) ? 1 : 0;
            seeded += seedLink(entityManager, 7054, 201) ? 1 : 0;
            seeded += seedLink(entityManager, 2916, 201) ? 1 : 0;

            transaction.commit();
            System.out.println("Seeded " + seeded + " LegalProfessionalCase records.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static boolean seedLink(
            EntityManager entityManager,
            int legalProfessionalId,
            int caseNumber) {

        LegalProfessionalCase.LegalProfessionalCaseId id =
                new LegalProfessionalCase.LegalProfessionalCaseId(
                        legalProfessionalId,
                        caseNumber
                );

        // The SQL script may already have inserted this composite-key row.
        if (entityManager.find(LegalProfessionalCase.class, id) != null) {
            return false;
        }

        LegalProfessional legalProfessional =
                entityManager.find(LegalProfessional.class, legalProfessionalId);
        CourtCase courtCase =
                entityManager.find(CourtCase.class, caseNumber);

        if (legalProfessional == null || courtCase == null) {
            throw new IllegalStateException(
                    "Missing legal professional " + legalProfessionalId
                            + " or court case " + caseNumber
            );
        }

        entityManager.persist(
                new LegalProfessionalCase(legalProfessional, courtCase)
        );
        return true;
    }
}