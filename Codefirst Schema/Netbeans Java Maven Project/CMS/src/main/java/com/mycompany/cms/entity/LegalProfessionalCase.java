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
@Table(name = "legal_professional_case")
@IdClass(LegalProfessionalCase.LegalProfessionalCaseId.class)
public class LegalProfessionalCase {

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(
        name = "legalprofessional_id",
        referencedColumnName = "legalprofessional_id",
        nullable = false
    )
    private LegalProfessional legalProfessional;

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(
        name = "case_number",
        referencedColumnName = "case_number",
        nullable = false
    )
    private CourtCase courtCase;

    public LegalProfessionalCase() {
    }

    public LegalProfessionalCase(
            LegalProfessional legalProfessional,
            CourtCase courtCase) {
        this.legalProfessional = legalProfessional;
        this.courtCase = courtCase;
    }

    public LegalProfessional getLegalProfessional() {
        return legalProfessional;
    }

    public void setLegalProfessional(LegalProfessional legalProfessional) {
        this.legalProfessional = legalProfessional;
    }

    public CourtCase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(CourtCase courtCase) {
        this.courtCase = courtCase;
    }

    public static class LegalProfessionalCaseId implements Serializable {

        private static final long serialVersionUID = 1L;

        private Integer legalProfessional;
        private Integer courtCase;

        public LegalProfessionalCaseId() {
        }

        public LegalProfessionalCaseId(
                Integer legalProfessional,
                Integer courtCase) {
            this.legalProfessional = legalProfessional;
            this.courtCase = courtCase;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof LegalProfessionalCaseId)) {
                return false;
            }
            LegalProfessionalCaseId that = (LegalProfessionalCaseId) object;
            return Objects.equals(legalProfessional, that.legalProfessional)
                    && Objects.equals(courtCase, that.courtCase);
        }

        @Override
        public int hashCode() {
            return Objects.hash(legalProfessional, courtCase);
        }
    }
}
