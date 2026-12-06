package com.mycompany.cms.seed;
import com.mycompany.cms.entity.Lawyer;
import com.mycompany.cms.entity.LawyerLitigant;
import com.mycompany.cms.entity.Litigant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LawyerLitigantSeeder {

    private LawyerLitigantSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            seedLink(entityManager, "EG-LAW-814", 2);
            seedLink(entityManager, "EG-LAW-927", 4);

            transaction.commit();
            System.out.println("Seeded LawyerLitigant records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void seedLink(
            EntityManager entityManager,
            String licenseNumber,
            Integer litigantId) {

        LawyerLitigant.LawyerLitigantId id =
                new LawyerLitigant.LawyerLitigantId(licenseNumber, litigantId);

        if (entityManager.find(LawyerLitigant.class, id) != null) {
            return;
        }

        Lawyer lawyer = entityManager.find(Lawyer.class, licenseNumber);
        Litigant litigant = entityManager.find(Litigant.class, litigantId);

        if (lawyer == null) {
            throw new IllegalStateException(
                    "Lawyer not found: " + licenseNumber);
        }
        if (litigant == null) {
            throw new IllegalStateException(
                    "Litigant not found: " + litigantId);
        }

        entityManager.persist(new LawyerLitigant(lawyer, litigant));
    }
}