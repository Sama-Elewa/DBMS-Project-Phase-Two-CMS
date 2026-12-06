package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.entity.CourtCase;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;

public class CourtCaseSeeder {

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Court court1 = entityManager.find(Court.class, 1);
            Court court2 = entityManager.find(Court.class, 2);

            if (court1 == null || court2 == null) {
                throw new IllegalStateException(
                    "Cannot seed court cases: court 1 or court 2 was not found."
                );
            }

            CourtCase case1 = new CourtCase(
                101,
                "Civil",
                LocalDate.of(2025, 11, 1),
                "Closed",
                court1
            );

            CourtCase case2 = new CourtCase(
                201,
                "Criminal",
                LocalDate.of(2025, 11, 3),
                "Appealed",
                court2
            );

            entityManager.persist(case1);
            entityManager.persist(case2);

            transaction.commit();
            System.out.println("Seeded two CourtCase records successfully.");

        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
