package com.mycompany.cms.service;

import com.mycompany.cms.entity.Court;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CourtService {
    private final EntityManager entityManager;

    public CourtService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Court updateCourtName(Integer courtId, String newCourtName) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Court court = entityManager.find(Court.class, courtId);
            if (court == null) {
                throw new IllegalArgumentException("Court not found: " + courtId);
            }

            court.setCourtName(newCourtName);
            transaction.commit();
            return court;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    public void deleteCourt(Integer courtId) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            Court court = entityManager.find(Court.class, courtId);
            if (court == null) {
                throw new IllegalArgumentException("Court not found: " + courtId);
            }

            entityManager.remove(court);
            transaction.commit();
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
