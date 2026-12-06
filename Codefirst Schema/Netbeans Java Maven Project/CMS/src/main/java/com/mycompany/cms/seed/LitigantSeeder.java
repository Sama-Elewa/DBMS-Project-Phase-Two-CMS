package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Litigant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class LitigantSeeder {

    private LitigantSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            entityManager.persist(new Litigant(
                    1, "Yehia", "Farouk", "plaintiff",
                    "+20 111 523 4709",
                    "7 El Batal Ahmed Abdel Aziz St., Agouza, Giza",
                    38, "2-880415-19-6314-5", "Reported", "Low income",
                    "Not assessed", "Importer"
            ));

            entityManager.persist(new Litigant(
                    2, "Rahma", "Nabil", "defendant",
                    "+20 157 805 5893",
                    "16 El Nozha St., El Nozha, Cairo",
                    36, "2-900712-11-4728-9", "None", "Moderate income",
                    "Stable", "Contractor"
            ));

            entityManager.persist(new Litigant(
                    3, "Shady", "Hassan", "plaintiff",
                    "+20 121 675 2857",
                    "53 El Teraa El Bolakia St., Shubra, Cairo",
                    32, "2-931217-27-5402-3", "Reported", "Low income",
                    "Not assessed", "Mechanic"
            ));

            entityManager.persist(new Litigant(
                    4, "Nasir", "Raouf", "defendant",
                    "+20 159 754 6141",
                    "8 El Khalifa El Maamoun St., Heliopolis, Cairo",
                    47, "2-790928-32-8051-7", "None", "Moderate income",
                    "Not assessed", "Accountant"
            ));

            transaction.commit();
            System.out.println("Seeded four Litigant records successfully.");
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
