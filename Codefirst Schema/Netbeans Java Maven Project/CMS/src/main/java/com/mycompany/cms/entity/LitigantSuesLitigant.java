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
    private CourtCase courtCase;

    public LitigantSuesLitigant() {
    }

    public LitigantSuesLitigant(Litigant plaintiff, Litigant defendant,
                                CourtCase courtCase) {
        this.plaintiff = plaintiff;
        this.defendant = defendant;
        this.courtCase = courtCase;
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

    public CourtCase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(CourtCase courtCase) {
        this.courtCase = courtCase;
    }

    public static class LitigantSuesLitigantId implements Serializable {

        private Integer plaintiff;
        private Integer defendant;

        public LitigantSuesLitigantId() {
        }

        public LitigantSuesLitigantId(Integer plaintiff, Integer defendant) {
            this.plaintiff = plaintiff;
            this.defendant = defendant;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof LitigantSuesLitigantId that)) {
                return false;
            }
            return Objects.equals(plaintiff, that.plaintiff)
                    && Objects.equals(defendant, that.defendant);
        }

        @Override
        public int hashCode() {
            return Objects.hash(plaintiff, defendant);
        }
    }
}
