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

            CourtCase case101 = entityManager.find(CourtCase.class, 101);
            CourtCase case201 = entityManager.find(CourtCase.class, 201);

            CourtRoom room101 = findRoom(entityManager, 1, 101);
            CourtRoom room201 = findRoom(entityManager, 2, 201);

            if (case101 == null || case201 == null) {
                throw new IllegalStateException(
                        "Cannot seed hearings: a required CourtCase was not found."
                );
            }

            if (room101 == null || room201 == null) {
                throw new IllegalStateException(
                        "Cannot seed hearings: a required CourtRoom was not found."
                );
            }

            entityManager.persist(new Hearing(
                    1,
                    LocalDate.parse("2026-11-21"),
                    LocalTime.parse("09:00:00"),
                    "Completed",
                    case101,
                    room101
            ));

            entityManager.persist(new Hearing(
                    2,
                    LocalDate.parse("2026-11-27"),
                    LocalTime.parse("10:30:00"),
                    "Completed",
                    case201,
                    room201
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

    private static CourtRoom findRoom(EntityManager entityManager,
                                      Integer courtId,
                                      Integer roomNumber) {
        List<CourtRoom> rooms = entityManager.createQuery(
                        "SELECT room FROM CourtRoom room "
                                + "WHERE room.court.courtId = :courtId "
                                + "AND room.roomNumber = :roomNumber",
                        CourtRoom.class
                )
                .setParameter("courtId", courtId)
                .setParameter("roomNumber", roomNumber)
                .setMaxResults(1)
                .getResultList();

        return rooms.isEmpty() ? null : rooms.get(0);
    }
}