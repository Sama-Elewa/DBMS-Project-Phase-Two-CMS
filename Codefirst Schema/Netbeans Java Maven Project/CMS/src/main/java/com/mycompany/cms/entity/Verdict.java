package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "verdict")
public class Verdict {

    @Id
    @Column(name = "verdict_id", nullable = false)
    private Integer verdictId;

    @Column(name = "verdict_date", nullable = false)
    private LocalDate verdictDate;

    @Column(name = "decision", nullable = false, columnDefinition = "TEXT")
    private String decision;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "case_number",
        referencedColumnName = "case_number",
        nullable = false,
        unique = true
    )
    private CourtCase courtCase;

    public Verdict() {
    }

    public Verdict(Integer verdictId, LocalDate verdictDate,
                   String decision, CourtCase courtCase) {
        this.verdictId = verdictId;
        this.verdictDate = verdictDate;
        this.decision = decision;
        this.courtCase = courtCase;
    }

    public Integer getVerdictId() {
        return verdictId;
    }

    public void setVerdictId(Integer verdictId) {
        this.verdictId = verdictId;
    }

    public LocalDate getVerdictDate() {
        return verdictDate;
    }

    public void setVerdictDate(LocalDate verdictDate) {
        this.verdictDate = verdictDate;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public CourtCase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(CourtCase courtCase) {
        this.courtCase = courtCase;
    }
}
