package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "lawyer")
public class Lawyer {

    @Id
    @Column(name = "bar_license_no", nullable = false, length = 50)
    private String barLicenseNo;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "phone", length = 30)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "specialization", length = 100)
    private String specialization;

    public Lawyer() {
    }

    public Lawyer(String barLicenseNo, String fullName, String phone,
                  String email, String specialization) {
        this.barLicenseNo = barLicenseNo;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.specialization = specialization;
    }

    public String getBarLicenseNo() {
        return barLicenseNo;
    }

    public void setBarLicenseNo(String barLicenseNo) {
        this.barLicenseNo = barLicenseNo;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Lawyer{" +
                "barLicenseNo='" + barLicenseNo + '\'' +
                ", fullName='" + fullName + '\'' +
                ", specialization='" + specialization + '\'' +
                '}';
    }
}
