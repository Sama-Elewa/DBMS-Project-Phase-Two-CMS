package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "legal_professional")
public class LegalProfessional {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "professional_id")
private Integer professionalId;

@Column(name = "full_name", nullable = false, length = 120)
private String fullName;

@Column(name = "role", nullable = false, length = 60)
private String role;

@Column(name = "license_number", length = 60)
private String licenseNumber;

@Column(name = "phone", length = 30)
private String phone;

@Column(name = "email", length = 100)
private String email;

public LegalProfessional() {
}

public LegalProfessional(String fullName, String role, String licenseNumber,
                         String phone, String email) {
    this.fullName = fullName;
    this.role = role;
    this.licenseNumber = licenseNumber;
    this.phone = phone;
    this.email = email;
}

public Integer getProfessionalId() {
    return professionalId;
}

public void setProfessionalId(Integer professionalId) {
    this.professionalId = professionalId;
}

public String getFullName() {
    return fullName;
}

public void setFullName(String fullName) {
    this.fullName = fullName;
}

public String getRole() {
    return role;
}

public void setRole(String role) {
    this.role = role;
}

public String getLicenseNumber() {
    return licenseNumber;
}

public void setLicenseNumber(String licenseNumber) {
    this.licenseNumber = licenseNumber;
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

@Override
public String toString() {
    return "LegalProfessional{" +
            "professionalId=" + professionalId +
            ", fullName='" + fullName + '\'' +
            ", role='" + role + '\'' +
            '}';
}
}
