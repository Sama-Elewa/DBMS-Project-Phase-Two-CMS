package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CourtCase;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;

public class CourtCaseSeeder {

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            CourtCase case1 = new CourtCase(
                    101, "Civil", LocalDate.parse("2026-11-01"), "Closed", 1
            );
            CourtCase case2 = new CourtCase(
                    102, "Criminal", LocalDate.parse(" 2026-11-03".trim()), "Appealed", 2
            );

            entityManager.persist(case1);
            entityManager.persist(case2);

            transaction.commit();
            System.out.println("Seeded Two CourtCase records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
