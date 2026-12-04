/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class DepartmentSeeder {
    private DepartmentSeeder() {
    }
    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

       try{
           transaction.begin();
           
           
           Department d1=new Department (1, 10, "Court Administration" );
           Department d2=new Department  (1, 11,"Case Filing and Records");
           Department d3=new Department (1, 12, "Clerical and Courtroom Support");
           Department d4=new Department (1, 13, "Security");
           Department d5=new Department  (2, 10, "Court Administration " );
           Department d6=new Department  (2, 11, "Case Filing and Records");
           Department d7=new Department (2, 12, "Clerical and Courtroom Support");
           Department d8=new Department (2, 13, "Security");
           entityManager.persist(d1);
           entityManager.persist(d2);
           entityManager.persist(d3);
           entityManager.persist(d4);
           entityManager.persist(d5);
           entityManager.persist(d6);
           entityManager.persist(d7);
           entityManager.persist(d8);
           transaction.commit();
           System.out.println("Seeded eight Department records successfully.");
       }
       catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
       }
    }}
        

