/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cms.seed;
import com.mycompany.cms.entity.Litigant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class LitigantSeeder {
    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

       try{
           transaction.begin();
           Litigant l1 = new Litigant(1, "Yehia", "Farouk", "plaintiff", "+20 111 523 4709", "7 El Batal Ahmed Abdel Aziz St., Agouza, Giza", 38, "2-880415-19-6314-5", "Reported", "Low income", "Not assessed", "Importer");
           Litigant l2 = new Litigant(2, "Rahma", "Nabil", "defendant", "+20 157 805 5893", "16 El Nozha St., El Nozha, Cairo", 36, "2-900712-11-4728-9", "None", "Moderate income", "Stable", "Contractor");
           Litigant l3 = new Litigant(3, "Shady", "Hassan", "plaintiff", "+20 121 675 2857", "53 El Teraa El Bolakia St., Shubra, Cairo", 32, "2-931217-27-5402-3", "Reported", "Low income", "Not assessed", "Mechanic");
           Litigant l4 = new Litigant (4, "Nasir", "Raouf", "defendant", "+20 159 754 6141", "8 El Khalifa El Maamoun St., Heliopolis, Cairo", 47, "2-790928-32-8051-7", "None", "Moderate income", "Not assessed", "Accountant");
           entityManager.persist(l1);
           entityManager.persist(l2);
           entityManager.persist(l3);
           entityManager.persist(l4);
            transaction.commit();
           System.out.println("Seeded Four Litigant records successfully.");
       }
       catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
       }
    }
}
