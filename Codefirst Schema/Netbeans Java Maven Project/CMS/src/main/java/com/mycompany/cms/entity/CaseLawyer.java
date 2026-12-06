package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "case_lawyer")
public class CaseLawyer {

    @EmbeddedId
    private CaseLawyerId id = new CaseLawyerId();

    @MapsId("caseNumber")
    @ManyToOne(optional = false)
    @JoinColumn(name = "case_number", nullable = false)
    private CourtCase courtCase;

    @MapsId("licenseNumber")
    @ManyToOne(optional = false)
    @JoinColumn(name = "license_number", nullable = false)
    private Lawyer lawyer;

    public CaseLawyer() {
    }

    public CaseLawyer(CourtCase courtCase, Lawyer lawyer) {
        setCourtCase(courtCase);
        setLawyer(lawyer);
    }

    public CaseLawyerId getId() {
        return id;
    }

    public CourtCase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(CourtCase courtCase) {
        this.courtCase = courtCase;
        id.setCaseNumber(
            courtCase == null ? null : courtCase.getCaseNumber()
        );
    }

    public Lawyer getLawyer() {
        return lawyer;
    }

    public void setLawyer(Lawyer lawyer) {
        this.lawyer = lawyer;
        id.setLicenseNumber(
            lawyer == null ? null : lawyer.getLicenseNumber()
        );
    }

    @Embeddable
    public static class CaseLawyerId implements Serializable {

        @Column(name = "case_number", nullable = false)
        private Integer caseNumber;

        @Column(name = "license_number", nullable = false, length = 50)
        private String licenseNumber;

        public CaseLawyerId() {
        }

        public CaseLawyerId(Integer caseNumber, String licenseNumber) {
            this.caseNumber = caseNumber;
            this.licenseNumber = licenseNumber;
        }

        public Integer getCaseNumber() {
            return caseNumber;
        }

        public void setCaseNumber(Integer caseNumber) {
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
            return Objects.equals(caseNumber, that.caseNumber)
                && Objects.equals(licenseNumber, that.licenseNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(caseNumber, licenseNumber);
        }
    }
}
