package com.mycompany.cms.seed;

import com.mycompany.cms.entity.CourtCase;
import com.mycompany.cms.entity.CourtRoom;
import com.mycompany.cms.entity.Hearing;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public final class HearingSeeder {

    private HearingSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            CourtCase courtCase = entityManager.find(CourtCase.class, 101);

            List<CourtRoom> courtRooms = entityManager
                    .createQuery("SELECT room FROM CourtRoom room", CourtRoom.class)
                    .setMaxResults(1)
                    .getResultList();

            if (courtCase == null) {
                throw new IllegalStateException(
                        "Cannot seed hearing: CourtCase with case number 101 was not found."
                );
            }

            if (courtRooms.isEmpty()) {
                throw new IllegalStateException(
                        "Cannot seed hearing: no CourtRoom records were found."
                );
            }

            entityManager.persist(new Hearing(
                    courtCase,
                    courtRooms.get(0),
                    LocalDate.of(2026, 12, 15),
                    LocalTime.of(10, 30),
                    "Scheduled",
                    "Initial hearing session"
            ));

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
