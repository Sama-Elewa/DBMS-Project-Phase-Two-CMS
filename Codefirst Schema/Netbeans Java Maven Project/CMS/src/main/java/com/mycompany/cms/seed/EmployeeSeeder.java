package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.entity.Department;
import com.mycompany.cms.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class EmployeeSeeder {

    private EmployeeSeeder() {
    }

    public static void seed(EntityManager entityManager) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();

            seedEmployee(entityManager,
                "2-700402-11-0377-8", "Sherif", "Omar",
                LocalDate.of(1970, 4, 2), "Male",
                "21 Ahmed Hosny St., Rabaa El-Addaweya",
                "Court Administrator", new BigDecimal("30000"),
                LocalDate.of(2018, 3, 12), 1, 10);

            seedEmployee(entityManager,
                "2-740528-29-6812-9", "Gamal", "Rashid",
                LocalDate.of(1974, 5, 28), "Male",
                "102 El Hegaz St., HELIOPOLIS",
                "Records Manager", new BigDecimal("14000"),
                LocalDate.of(2020, 9, 1), 1, 11);

            seedEmployee(entityManager,
                "2-980724-24-7317-5", "Gihan", "Samir",
                LocalDate.of(1998, 7, 24), "Female",
                "Ali EL Guindy St., Off Ahmed Fakhry St., Zone No.6",
                "Judicial Assistant", new BigDecimal("10000"),
                LocalDate.of(2022, 6, 20), 1, 12);

            seedEmployee(entityManager,
                "2-840626-16-7238-1", "Silvia", "Hadi",
                LocalDate.of(1984, 6, 26), "Female",
                "12 Teba St., From Gameat El Dewal St. Mohandeseen",
                "Security Manager", new BigDecimal("22000"),
                LocalDate.of(2019, 11, 4), 1, 13);

            seedEmployee(entityManager,
                "2-970112-19-2706-7", "Vivienne", "Ismail",
                LocalDate.of(1997, 1, 12), "Female",
                "El-Manashy Rd., Sevil",
                "Finance Officer", new BigDecimal("10000"),
                LocalDate.of(2023, 2, 15), 2, 10);

            seedEmployee(entityManager,
                "2-760318-18-2470-1", "Doaa", "Shaker",
                LocalDate.of(1976, 3, 18), "Female",
                "42 El Nasr St., Maadi, Cairo",
                "Case Processing Officer", new BigDecimal("8000"),
                LocalDate.of(2020, 1, 20), 2, 11);

            seedEmployee(entityManager,
                "2-921008-21-9364-9", "Maged", "Amin",
                LocalDate.of(1992, 10, 8), "Male",
                "28 El Sultan Hussein St., Sidi Gaber, Alexandria",
                "Court Reporter", new BigDecimal("10000"),
                LocalDate.of(2021, 9, 1), 2, 12);

            seedEmployee(entityManager,
                "2-820211-13-6042-7", "Aya", "Mahmoud",
                LocalDate.of(1982, 2, 11), "Female",
                "11 El Bahr St., Damietta",
                "Bailiff", new BigDecimal("15000"),
                LocalDate.of(2022, 2, 15), 2, 13);

            transaction.commit();
            System.out.println("Seeded Employee records successfully.");

        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void seedEmployee(
        EntityManager entityManager,
        String ssn,
        String firstName,
        String secondName,
        LocalDate birthDate,
        String sex,
        String address,
        String position,
        BigDecimal salary,
        LocalDate hireDate,
        int courtId,
        int departmentNumber
    ) {
        if (entityManager.find(Employee.class, ssn) != null) {
            return;
        }

        Court court = entityManager.find(Court.class, courtId);

        if (court == null) {
            System.out.println(
                "Skipped employee " + ssn + ": court " + courtId + " was not found."
            );
            return;
        }

        Department department = entityManager.createQuery(
                "SELECT d FROM Department d " +
                "WHERE d.id.courtId = :courtId " +
                "AND d.id.departmentNumber = :departmentNumber",
                Department.class
            )
            .setParameter("courtId", courtId)
            .setParameter("departmentNumber", departmentNumber)
            .getResultStream()
            .findFirst()
            .orElse(null);

        if (department == null) {
            System.out.println(
                "Skipped employee " + ssn +
                ": department " + departmentNumber +
                " for court " + courtId + " was not found."
            );
            return;
        }

        Employee employee = new Employee();
        employee.setSsn(ssn);
        employee.setFirstName(firstName);
        employee.setSecondName(secondName);
        employee.setBdate(birthDate);
        employee.setSex(sex);
        employee.setAddress(address);
        employee.setPosition(position);
        employee.setSalary(salary);
        employee.setHireDate(hireDate);
        employee.setCourt(court);
        employee.setDepartment(department);

        entityManager.persist(employee);
    }
}
