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
@Table(name = "case_witness")
@IdClass(CaseWitness.CaseWitnessId.class)
public class CaseWitness {

    @Id
    @ManyToOne
    @JoinColumn(name = "case_number", nullable = false)
    private CourtCase courtCase;

    @Id
    @ManyToOne
    @JoinColumn(name = "witness_ssn", nullable = false)
    private Witness witness;

    @Column(name = "relationship_to_case", length = 150)
    private String relationshipToCase;

    // Required by JPA
    public CaseWitness() {
    }

    public CaseWitness(CourtCase courtCase, Witness witness, String relationshipToCase) {
        this.courtCase = courtCase;
        this.witness = witness;
        this.relationshipToCase = relationshipToCase;
    }

    public CourtCase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(CourtCase courtCase) {
        this.courtCase = courtCase;
    }

    public Witness getWitness() {
        return witness;
    }

    public void setWitness(Witness witness) {
        this.witness = witness;
    }

    public String getRelationshipToCase() {
        return relationshipToCase;
    }

    public void setRelationshipToCase(String relationshipToCase) {
        this.relationshipToCase = relationshipToCase;
    }

    @Override
    public String toString() {
        return "CaseWitness{" +
                "caseNumber=" + (courtCase != null ? courtCase.getCaseNumber() : null) +
                ", witnessSsn=" + (witness != null ? witness.getSsn() : null) +
                ", relationshipToCase='" + relationshipToCase + '\'' +
                '}';
    }

    public static class CaseWitnessId implements Serializable {

        // These names match the association fields above.
        // Their types match the IDs of CourtCase and Witness.
        private int courtCase;
        private String witness;

        public CaseWitnessId() {
        }

        public CaseWitnessId(int courtCase, String witness) {
            this.courtCase = courtCase;
            this.witness = witness;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof CaseWitnessId)) return false;

            CaseWitnessId other = (CaseWitnessId) obj;
            return courtCase == other.courtCase
                    && Objects.equals(witness, other.witness);
        }

        @Override
        public int hashCode() {
            return Objects.hash(courtCase, witness);
        }
    }
}
