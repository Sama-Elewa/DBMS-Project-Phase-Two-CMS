package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "lawyer_litigant")
@IdClass(LawyerLitigant.LawyerLitigantId.class)
public class LawyerLitigant {

    @Id
    @ManyToOne
    @JoinColumn(name = "lawyer_license_no", nullable = false)
    private Lawyer lawyer;

    @Id
    @ManyToOne
    @JoinColumn(name = "litigant_id", nullable = false)
    private Litigant litigant;

    @Column(name = "representation_type", length = 80)
    private String representationType;

    public LawyerLitigant() {
    }

    public LawyerLitigant(Lawyer lawyer, Litigant litigant, String representationType) {
        this.lawyer = lawyer;
        this.litigant = litigant;
        this.representationType = representationType;
    }

    public Lawyer getLawyer() {
        return lawyer;
    }

    public void setLawyer(Lawyer lawyer) {
        this.lawyer = lawyer;
    }

    public Litigant getLitigant() {
        return litigant;
    }

    public void setLitigant(Litigant litigant) {
        this.litigant = litigant;
    }

    public String getRepresentationType() {
        return representationType;
    }

    public void setRepresentationType(String representationType) {
        this.representationType = representationType;
    }

    @Override
    public String toString() {
        return "LawyerLitigant{" +
                "lawyerLicenseNo=" + (lawyer != null ? lawyer.getBarLicenseNo() : null) +
                ", litigant=" + litigant +
                ", representationType='" + representationType + '\'' +
                '}';
    }

    public static class LawyerLitigantId implements Serializable {
        private String lawyer;
        private int litigant;

        public LawyerLitigantId() {
        }

        public LawyerLitigantId(String lawyer, int litigant) {
            this.lawyer = lawyer;
            this.litigant = litigant;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof LawyerLitigantId that)) return false;
            return litigant == that.litigant &&
                   Objects.equals(lawyer, that.lawyer);
        }

        @Override
        public int hashCode() {
            return Objects.hash(lawyer, litigant);
        }
    }
}