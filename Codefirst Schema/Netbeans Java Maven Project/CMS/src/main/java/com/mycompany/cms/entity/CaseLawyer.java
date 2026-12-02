
package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "case_lawyer")
public class CaseLawyer {

    @EmbeddedId
    private CaseLawyerId id;

    // Default constructor
    public CaseLawyer() {
    }

    // Parameterized constructor
    public CaseLawyer(int caseNumber, String licenseNumber) {
        this.id = new CaseLawyerId(caseNumber, licenseNumber);
    }

    // Getters and Setters
    public CaseLawyerId getId() {
        return id;
    }

    public void setId(CaseLawyerId id) {
        this.id = id;
    }

    public int getCaseNumber() {
        return id != null ? id.getCaseNumber() : 0;
    }

    public void setCaseNumber(int caseNumber) {
        if (this.id == null) {
            this.id = new CaseLawyerId();
        }
        this.id.setCaseNumber(caseNumber);
    }

    public String getLicenseNumber() {
        return id != null ? id.getLicenseNumber() : null;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (this.id == null) {
            this.id = new CaseLawyerId();
        }
        this.id.setLicenseNumber(licenseNumber);
    }

    // Composite Primary Key class
    @Embeddable
    public static class CaseLawyerId implements Serializable {

        @Column(name = "case_number", nullable = false)
        private int caseNumber;

        @Column(name = "license_number", nullable = false, length = 50)
        private String licenseNumber;

        public CaseLawyerId() {
        }

        public CaseLawyerId(int caseNumber, String licenseNumber) {
            this.caseNumber = caseNumber;
            this.licenseNumber = licenseNumber;
        }

        public int getCaseNumber() {
            return caseNumber;
        }

        public void setCaseNumber(int caseNumber) {
            this.caseNumber = caseNumber;
        }

        public String getLicenseNumber() {
            return licenseNumber;
        }

        public void setLicenseNumber(String licenseNumber) {
            this.licenseNumber = licenseNumber;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof CaseLawyerId)) {
                return false;
            }

            CaseLawyerId that = (CaseLawyerId) object;

            return caseNumber == that.caseNumber
                    && Objects.equals(licenseNumber, that.licenseNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(caseNumber, licenseNumber);
        }
    }
}
