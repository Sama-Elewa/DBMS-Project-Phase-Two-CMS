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
    private Integer litigantId;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "role", length = 200)
    private String role;

    @Column(name = "contact_info", nullable = false, length = 200)
    private String contactInfo;

    @Column(name = "address", nullable = false, length = 200)
    private String address;

    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "ssn", nullable = false, unique = true, length = 100)
    private String ssn;

    @Column(name = "criminal_record", nullable = false, length = 200)
    private String criminalRecord;

    @Column(name = "financial_status", length = 100)
    private String financialStatus;

    @Column(name = "psychological_status", nullable = false, length = 200)
    private String psychologicalStatus;

    @Column(name = "position", length = 100)
    private String position;

    public Litigant() {
    }

    public Litigant(Integer litigantId, String firstName, String lastName,
                    String role, String contactInfo, String address,
                    Integer age, String ssn, String criminalRecord,
                    String financialStatus, String psychologicalStatus,
                    String position) {
        this.litigantId = litigantId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.contactInfo = contactInfo;
        this.address = address;
        this.age = age;
        this.ssn = ssn;
        this.criminalRecord = criminalRecord;
        this.financialStatus = financialStatus;
        this.psychologicalStatus = psychologicalStatus;
        this.position = position;
    }

    public Integer getLitigantId() {
        return litigantId;
    }

    public void setLitigantId(Integer litigantId) {
        this.litigantId = litigantId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public String getCriminalRecord() {
        return criminalRecord;
    }

    public void setCriminalRecord(String criminalRecord) {
        this.criminalRecord = criminalRecord;
    }

    public String getFinancialStatus() {
        return financialStatus;
    }

    public void setFinancialStatus(String financialStatus) {
        this.financialStatus = financialStatus;
    }

    public String getPsychologicalStatus() {
        return psychologicalStatus;
    }

    public void setPsychologicalStatus(String psychologicalStatus) {
        this.psychologicalStatus = psychologicalStatus;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
