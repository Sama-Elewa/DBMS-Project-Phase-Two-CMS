package com.mycompany.cms.entity;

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
    @ManyToOne(optional = false)
    @JoinColumn(
        name = "license_number",
        referencedColumnName = "license_number",
        nullable = false
    )
    private Lawyer lawyer;

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(
        name = "litigant_id",
        referencedColumnName = "litigant_id",
        nullable = false
    )
    private Litigant litigant;

    public LawyerLitigant() {
    }

    public LawyerLitigant(Lawyer lawyer, Litigant litigant) {
        this.lawyer = lawyer;
        this.litigant = litigant;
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

    public static class LawyerLitigantId implements Serializable {

        private static final long serialVersionUID = 1L;

        private String lawyer;
        private Integer litigant;

        public LawyerLitigantId() {
        }

        public LawyerLitigantId(String lawyer, Integer litigant) {
            this.lawyer = lawyer;
            this.litigant = litigant;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof LawyerLitigantId)) {
                return false;
            }
            LawyerLitigantId that = (LawyerLitigantId) object;
            return Objects.equals(lawyer, that.lawyer)
                    && Objects.equals(litigant, that.litigant);
        }

        @Override
        public int hashCode() {
            return Objects.hash(lawyer, litigant);
        }
    }
}
