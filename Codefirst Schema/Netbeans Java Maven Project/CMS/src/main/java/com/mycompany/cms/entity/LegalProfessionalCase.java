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
@Table(name = "legal_professional_case")
@IdClass(LegalProfessionalCase.LegalProfessionalCaseId.class)
public class LegalProfessionalCase {

@Id
@ManyToOne
@JoinColumn(name = "case_number", nullable = false)
private Courtcase courtCase;

@Id
@ManyToOne
@JoinColumn(name = "professional_id", nullable = false)
private LegalProfessional legalProfessional;

@Column(name = "assignment_role", length = 80)
private String assignmentRole;

public LegalProfessionalCase() {
}

public LegalProfessionalCase(Courtcase courtCase, LegalProfessional legalProfessional,
                             String assignmentRole) {
    this.courtCase = courtCase;
    this.legalProfessional = legalProfessional;
    this.assignmentRole = assignmentRole;
}

public Courtcase getCourtCase() {
    return courtCase;
}

public void setCourtCase(Courtcase courtCase) {
    this.courtCase = courtCase;
}

public LegalProfessional getLegalProfessional() {
    return legalProfessional;
}

public void setLegalProfessional(LegalProfessional legalProfessional) {
    this.legalProfessional = legalProfessional;
}

public String getAssignmentRole() {
    return assignmentRole;
}

public void setAssignmentRole(String assignmentRole) {
    this.assignmentRole = assignmentRole;
}

@Override
public String toString() {
    return "LegalProfessionalCase{" +
            "caseNumber=" + (courtCase != null ? courtCase.getCaseNumber() : null) +
            ", professionalId=" + (legalProfessional != null ? legalProfessional.getProfessionalId() : null) +
            ", assignmentRole='" + assignmentRole + '\'' +
            '}';
}

public static class LegalProfessionalCaseId implements Serializable {
    private int courtCase;
    private int legalProfessional;

    public LegalProfessionalCaseId() {
    }

    public LegalProfessionalCaseId(int courtCase, int legalProfessional) {
        this.courtCase = courtCase;
        this.legalProfessional = legalProfessional;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LegalProfessionalCaseId that)) return false;
        return courtCase == that.courtCase &&
               legalProfessional == that.legalProfessional;
    }

    @Override
    public int hashCode() {
        return Objects.hash(courtCase, legalProfessional);
    }
}
}
