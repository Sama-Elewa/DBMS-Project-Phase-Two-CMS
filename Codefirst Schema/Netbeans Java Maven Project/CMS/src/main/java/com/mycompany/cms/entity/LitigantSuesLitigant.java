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
@Table(name = "litigant_sues_litigant")
@IdClass(LitigantSuesLitigant.LitigantSuesLitigantId.class)
public class LitigantSuesLitigant {

    @Id
    @ManyToOne
    @JoinColumn(name = "plaintiff_id", nullable = false)
    private Litigant plaintiff;

    @Id
    @ManyToOne
    @JoinColumn(name = "defendant_id", nullable = false)
    private Litigant defendant;

    @ManyToOne
    @JoinColumn(name = "case_number")
    private Courtcase courtCase;

    @Column(name = "claim_summary", length = 250)
    private String claimSummary;

    public LitigantSuesLitigant() {
    }

    public LitigantSuesLitigant(Litigant plaintiff, Litigant defendant,
                              Courtcase courtCase, String claimSummary) {
        this.plaintiff = plaintiff;
        this.defendant = defendant;
        this.courtCase = courtCase;
        this.claimSummary = claimSummary;
    }

    public Litigant getPlaintiff() {
        return plaintiff;
    }

    public void setPlaintiff(Litigant plaintiff) {
        this.plaintiff = plaintiff;
    }

    public Litigant getDefendant() {
        return defendant;
    }

    public void setDefendant(Litigant defendant) {
        this.defendant = defendant;
    }

    public Courtcase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(Courtcase courtCase) {
        this.courtCase = courtCase;
    }

    public String getClaimSummary() {
        return claimSummary;
    }

    public void setClaimSummary(String claimSummary) {
        this.claimSummary = claimSummary;
    }

    @Override
    public String toString() {
        return "LitigantSuesLitigant{" +
                "plaintiff=" + plaintiff +
                ", defendant=" + defendant +
                ", caseNumber=" + (courtCase != null ? courtCase.getCaseNumber() : null) +
                '}';
    }

    public static class LitigantSuesLitigantId implements Serializable {
        private int plaintiff;
        private int defendant;

        public LitigantSuesLitigantId() {
        }

        public LitigantSuesLitigantId(int plaintiff, int defendant) {
            this.plaintiff = plaintiff;
            this.defendant = defendant;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof LitigantSuesLitigantId that)) return false;
            return plaintiff == that.plaintiff &&
                   defendant == that.defendant;
        }

        @Override
        public int hashCode() {
            return Objects.hash(plaintiff, defendant);
        }
    }
}