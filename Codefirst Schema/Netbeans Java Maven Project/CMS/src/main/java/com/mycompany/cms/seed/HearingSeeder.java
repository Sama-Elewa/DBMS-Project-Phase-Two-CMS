package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CourtRoom;
import com.mycompany.cms.entity.Courtcase;
import com.mycompany.cms.entity.Hearing;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.time.LocalTime;

public final class HearingSeeder {

private HearingSeeder() {
}

public static void seed(EntityManager entityManager) {
    EntityTransaction transaction = entityManager.getTransaction();

    try {
        transaction.begin();

        Courtcase case1 = entityManager.find(Courtcase.class, 1);
        CourtRoom room1 = entityManager.find(CourtRoom.class, 1);

        if (case1 != null) {
            entityManager.persist(new Hearing(
                    case1,
                    room1,
                    LocalDate.of(2026, 12, 15),
                    LocalTime.of(10, 30),
                    "Scheduled",
                    "Initial hearing session"
            ));
        }

        transaction.commit();
        System.out.println("Seeded Hearing records successfully.");
    } catch (RuntimeException exception) {
        if (transaction.isActive()) {
            transaction.rollback();
        }
        throw exception;
    }
}
}
