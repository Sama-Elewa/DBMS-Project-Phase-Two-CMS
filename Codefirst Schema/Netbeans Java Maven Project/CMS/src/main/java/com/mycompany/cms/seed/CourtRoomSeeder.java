
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.entity.CourtRoom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class CourtRoomSeeder {

    private CourtRoomSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Court court1 = entityManager.find(Court.class, 1);
            Court court2 = entityManager.find(Court.class, 2);

            if (court1 != null) {
                entityManager.persist(new CourtRoom(court1, 101, 60));
            }
            if (court2 != null) {
                entityManager.persist(new CourtRoom(court2, 201, 100));
            }

            transaction.commit();
            System.out.println("Seeded CourtRoom records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}