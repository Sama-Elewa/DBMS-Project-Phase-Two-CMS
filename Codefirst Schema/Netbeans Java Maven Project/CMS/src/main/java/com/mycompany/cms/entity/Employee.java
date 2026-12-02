package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @Column(name = "ssn", nullable = false, length = 20)
    private String ssn;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "second_name", nullable = false, length = 100)
    private String secondName;

    @Column(name = "bdate", nullable = false)
    private LocalDate bdate;

    @Column(name = "sex", length = 10)
    private String sex;

    @Column(name = "address", length = 200)
    private String address;

    @Column(name = "position", nullable = false, length = 100)
    private String position;

    @Column(name = "salary", nullable = false, precision = 12, scale = 2)
    private BigDecimal salary;

    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @Column(name = "court_id", nullable = false)
    private Integer courtId;

    @Column(name = "department_number", nullable = false)
    private Integer departmentNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "court_id",
        referencedColumnName = "court_id",
        insertable = false,
        updatable = false
    )
    private Court court;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
        @JoinColumn(
            name = "court_id",
            referencedColumnName = "court_id",
            insertable = false,
            updatable = false
        ),
        @JoinColumn(
            name = "department_number",
            referencedColumnName = "department_number",
            insertable = false,
            updatable = false
        )
    })
    private Department department;

    // Required by JPA
    public Employee() {
    }

    public Employee(String ssn, String firstName, String secondName,
                    LocalDate bdate, String sex, String address,
                    String position, BigDecimal salary, LocalDate hireDate,
                    Court court, Department department) {
        this.ssn = ssn;
        this.firstName = firstName;
        this.secondName = secondName;
        this.bdate = bdate;
        this.sex = sex;
        this.address = address;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        setCourt(court);
        setDepartment(department);
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public LocalDate getBdate() {
        return bdate;
    }

    public void setBdate(LocalDate bdate) {
        this.bdate = bdate;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public Integer getCourtId() {
        return courtId;
    }

    public void setCourtId(Integer courtId) {
        this.courtId = courtId;
    }

    public Integer getDepartmentNumber() {
        return departmentNumber;
    }

    public void setDepartmentNumber(Integer departmentNumber) {
        this.departmentNumber = departmentNumber;
    }

    public Court getCourt() {
        return court;
    }

    public void setCourt(Court court) {
        this.court = court;
        this.courtId = court != null ? court.getCourtId() : null;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;

        if (department != null) {
            this.departmentNumber = department.getDepartmentNumber();
            this.courtId = department.getCourtId();
        }
    }
}
