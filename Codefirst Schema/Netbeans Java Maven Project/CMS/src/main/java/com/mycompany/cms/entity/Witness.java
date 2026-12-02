
package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "witness")
public class Witness {

    @Id
    @Column(name = "ssn", nullable = false, length = 50)
    private String ssn;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "address", length = 200)
    private String address;

    @Column(name = "contact_info", length = 100)
    private String contactInfo;

    @Column(name = "criminal_record", length = 200)
    private String criminalRecord;

    @Column(name = "financial_status", length = 100)
    private String financialStatus;

    @Column(name = "psychological_status", length = 100)
    private String psychologicalStatus;

    @Column(name = "position", length = 100)
    private String position;

    public Witness() {
        // Required by Jakarta Persistence.
    }

    public Witness(String ssn, String name, String address, String contactInfo,
                   String criminalRecord, String financialStatus,
                   String psychologicalStatus, String position) {
        this.ssn = ssn;
        this.name = name;
        this.address = address;
        this.contactInfo = contactInfo;
        this.criminalRecord = criminalRecord;
        this.financialStatus = financialStatus;
        this.psychologicalStatus = psychologicalStatus;
        this.position = position;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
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

    @Override
    public String toString() {
        return "Witness{" +
                "ssn='" + ssn + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", contactInfo='" + contactInfo + '\'' +
                ", criminalRecord='" + criminalRecord + '\'' +
                ", financialStatus='" + financialStatus + '\'' +
                ", psychologicalStatus='" + psychologicalStatus + '\'' +
                ", position='" + position + '\'' +
                '}';
    }
}