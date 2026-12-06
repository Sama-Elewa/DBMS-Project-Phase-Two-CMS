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

    public CaseWitness() {
    }

    public CaseWitness(CourtCase courtCase, Witness witness,
                       String relationshipToCase) {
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

    public static class CaseWitnessId implements Serializable {

        private Integer courtCase;
        private String witness;

        public CaseWitnessId() {
        }

        public CaseWitnessId(Integer courtCase, String witness) {
            this.courtCase = courtCase;
            this.witness = witness;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof CaseWitnessId that)) {
                return false;
            }
            return Objects.equals(courtCase, that.courtCase)
                    && Objects.equals(witness, that.witness);
        }

        @Override
        public int hashCode() {
            return Objects.hash(courtCase, witness);
        }
    }
}
