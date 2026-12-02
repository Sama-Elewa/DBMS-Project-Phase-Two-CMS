package com.mycompany.cms.seed;

import com.mycompany.cms.entity.Court;
import com.mycompany.cms.entity.Department;
import com.mycompany.cms.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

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
                "Court Administrator", "30000", "2018-03-12", 1, 10);

            seedEmployee(entityManager,
                "2-740528-29-6812-9", "Gamal", "Rashid",
                LocalDate.of(1974, 5, 28), "Male",
                "102 El Hegaz St., HELIOPOLIS",
                "Records Manager", "14000", "2020-09-01", 1, 11);

            seedEmployee(entityManager,
                "2-980724-24-7317-5", "Gihan", "Samir",
                LocalDate.of(1998, 7, 24), "Female",
                "Ali EL Guindy St., Off Ahmed Fakhry St., Zone No.6",
                "Judicial Assistant", "10000", "2022-06-20", 1, 12);

            seedEmployee(entityManager,
                "2-840626-16-7238-1", "Silvia", "Hadi",
                LocalDate.of(1984, 6, 26), "Female",
                "12 Teba St., From Gameat El Dewal St. Mohandeseen",
                "Security Manager", "22000", "2019-11-04", 1, 13);

            seedEmployee(entityManager,
                "2-970112-19-2706-7", "Vivienne", "Ismail",
                LocalDate.of(1997, 1, 12), "Female",
                "El-Manashy Rd., Sevil",
                "Finance Officer", "10000", "2023-02-15", 2, 10);

            seedEmployee(entityManager,
                "2-760318-18-2470-1", "Doaa", "Shaker",
                LocalDate.of(1976, 3, 18), "Female",
                "42 El Nasr St., Maadi, Cairo",
                "Case Processing Officer", "8000", "2020-01-20", 2, 11);

            seedEmployee(entityManager,
                "2-921008-21-9364-9", "Maged", "Amin",
                LocalDate.of(1992, 10, 8), "Male",
                "28 El Sultan Hussein St., Sidi Gaber, Alexandria",
                "Court Reporter", "10000", "2021-09-01", 2, 12);

            seedEmployee(entityManager,
                "2-820211-13-6042-7", "Aya", "Mahmoud",
                LocalDate.of(1982, 2, 11), "Female",
                "11 El Bahr St., Damietta",
                "Bailiff", "15000", "2022-02-15", 2, 13);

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
        String salary,
        String hireDate,
        int courtId,
        int departmentNumber
    ) {
        if (entityManager.find(Employee.class, ssn) != null) {
            return;
        }

        Court court = entityManager.find(Court.class, courtId);

        List<?> departmentResults = entityManager.createNativeQuery(
            "SELECT * FROM department " +
            "WHERE court_id = ? AND department_number = ?",
            Department.class
        )
        .setParameter(1, courtId)
        .setParameter(2, departmentNumber)
        .getResultList();

        Department department = departmentResults.isEmpty()
            ? null
            : (Department) departmentResults.get(0);

        if (court == null || department == null) {
            System.out.println(
                "Skipped employee " + ssn + ": court " + courtId +
                " or department " + departmentNumber + " was not found."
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
        employee.setSalary(new BigDecimal(salary));
        employee.setHireDate(LocalDate.parse(hireDate));
        employee.setCourt(court);
        employee.setDepartment(department);

        entityManager.persist(employee);
    }
}
