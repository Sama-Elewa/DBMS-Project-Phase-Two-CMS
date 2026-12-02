
package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Employee;
import com.mycompany.cms.entity.Court;
import com.mycompany.cms.entity.Department;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeSeeder {

    public static void seed(EntityManager entityManager) {

        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            // Get the Court
            Court court = entityManager.find(Court.class, 1);

            if (court == null) {
                throw new IllegalStateException(
                    "Court with ID 1 was not found."
                );
            }

            // Get the Department
            Department department = entityManager.createQuery(
                "SELECT d FROM Department d WHERE d.departmentNumber = :number",
                Department.class
            )
            .setParameter("number", 1)
            .getResultStream()
            .findFirst()
            .orElseThrow(() -> new IllegalStateException(
                "Department with number 1 was not found."
            ));

            // Create Employee 1 if not already exists
            if (entityManager.find(Employee.class, "EMP1001") == null) {

                Employee employee1 = new Employee();

                employee1.setSsn("EMP1001");
                employee1.setFirstName("Ahmed");
                employee1.setSecondName("Ali");
                employee1.setBdate(LocalDate.of(1990, 5, 12));
                employee1.setSex("Male");
                employee1.setAddress("Cairo");
                employee1.setPosition("Manager");
                employee1.setSalary(new BigDecimal("15000.00"));
                employee1.setHireDate(LocalDate.of(2020, 1, 10));

                employee1.setCourt(court);
                employee1.setDepartment(department);

                entityManager.persist(employee1);
            }

            // Create Employee 2 if not already exists
            if (entityManager.find(Employee.class, "EMP1002") == null) {

                Employee employee2 = new Employee();

                employee2.setSsn("EMP1002");
                employee2.setFirstName("Mona");
                employee2.setSecondName("Hassan");
                employee2.setBdate(LocalDate.of(1995, 8, 20));
                employee2.setSex("Female");
                employee2.setAddress("Giza");
                employee2.setPosition("Secretary");
                employee2.setSalary(new BigDecimal("8000.00"));
                employee2.setHireDate(LocalDate.of(2022, 3, 15));

                employee2.setCourt(court);
                employee2.setDepartment(department);

                entityManager.persist(employee2);
            }

            transaction.commit();

            System.out.println("Employees seeded successfully.");

        } catch (RuntimeException exception) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw exception;
        }
    }
}
