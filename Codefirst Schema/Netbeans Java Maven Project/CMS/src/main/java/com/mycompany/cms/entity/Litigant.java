package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "litigant")
public class Litigant {

    @Id
    @Column(name = "litigant_id", nullable = false)
    private int l_id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstname;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastname;

    @Column(name = "role", length = 200)
    private String role;

    @Column(name = "contact_info", nullable = false, length = 200)
    private String contact_info;

    @Column(name = "address", nullable = false, length = 200)
    private String address;

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "ssn", nullable = false, unique = true, length = 100)
    private String lssn;

    @Column(name = "criminal_record", nullable = false, length = 200)
    private String criminal_record;

    @Column(name = "financial_status", length = 100)
    private String financial_status;

    @Column(name = "psychological_status", nullable = false, length = 200)
    private String psychological_status;

    @Column(name = "position", length = 100)
    private String position;

    // Required by JPA
    public Litigant() {
    }

    public Litigant(
            int id,
            String firstname,
            String lastname,
            String role,
            String contactInfo,
            String address,
            int age,
            String ssn,
            String criminalRecord,
            String financialStatus,
            String psychologicalStatus,
            String position) {
        this.l_id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.role = role;
        this.contact_info = contactInfo;
        this.address = address;
        this.age = age;
        this.lssn = ssn;
        this.criminal_record = criminalRecord;
        this.financial_status = financialStatus;
        this.psychological_status = psychologicalStatus;
        this.position = position;
    }

    public int getId() {
        return l_id;
    }

    public void setId(int id) {
        this.l_id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContactInfo() {
        return contact_info;
    }

    public void setContactInfo(String contactInfo) {
        this.contact_info = contactInfo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSsn() {
        return lssn;
    }

    public void setSsn(String ssn) {
        this.lssn = ssn;
    }

    public String getCriminalRecord() {
        return criminal_record;
    }

    public void setCriminalRecord(String criminalRecord) {
        this.criminal_record = criminalRecord;
    }

    public String getFinancialStatus() {
        return financial_status;
    }

    public void setFinancialStatus(String financialStatus) {
        this.financial_status = financialStatus;
    }

    public String getPsychologicalStatus() {
        return psychological_status;
    }

    public void setPsychologicalStatus(String psychologicalStatus) {
        this.psychological_status = psychologicalStatus;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
