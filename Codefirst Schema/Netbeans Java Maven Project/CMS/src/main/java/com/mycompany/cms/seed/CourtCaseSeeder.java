/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cms.seed;
import com.mycompany.cms.entity.Courtcase;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;



public class CourtCaseSeeder {
    
    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();
        try{
             transaction.begin();
             Courtcase case1 =new Courtcase (101, "Civil",LocalDate.parse("2026-11-01"), "Closed", 1);
             Courtcase case2 =new Courtcase (102, "Criminal",LocalDate.parse(" 2026-11-03"), "Appealed", 2);
             entityManager.persist(case1);
             entityManager.persist(case2);
             transaction.commit();
             System.out.println("Seeded Two Courtcase records successfully.");
              
        }
        catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
       }
    }

}
