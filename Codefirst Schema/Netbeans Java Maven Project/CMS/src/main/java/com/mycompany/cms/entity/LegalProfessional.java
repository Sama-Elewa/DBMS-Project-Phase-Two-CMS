package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "legal_professional")
public class LegalProfessional {

    @Id
    @Column(name = "legal_professional_id", nullable = false)
    private Integer legalprofessionalId;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "second_name", nullable = false, length = 100)
    private String secondName;

    @Column(name = "position", nullable = false, length = 60)
    private String position;

    @Column(name = "office_number", length = 30)
    private String officeNumber;

    public LegalProfessional() {
    }

    public LegalProfessional(Integer legalprofessionalId, String firstName,
                             String secondName, String position,
                             String officeNumber) {
        this.legalprofessionalId = legalprofessionalId;
        this.firstName = firstName;
        this.secondName = secondName;
        this.position = position;
        this.officeNumber = officeNumber;
    }

    public Integer getLegalprofessionalId() {
        return legalprofessionalId;
    }

    public void setLegalprofessionalId(Integer legalprofessionalId) {
        this.legalprofessionalId = legalprofessionalId;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getOfficeNumber() {
        return officeNumber;
    }

    public void setOfficeNumber(String officeNumber) {
        this.officeNumber = officeNumber;
    }

    @Override
    public String toString() {
        return "LegalProfessional{" +
                "legalprofessionalId=" + legalprofessionalId +
                ", firstName='" + firstName + '\'' +
                ", secondName='" + secondName + '\'' +
                ", position='" + position + '\'' +
                ", officeNumber='" + officeNumber + '\'' +
                '}';
    }
}
