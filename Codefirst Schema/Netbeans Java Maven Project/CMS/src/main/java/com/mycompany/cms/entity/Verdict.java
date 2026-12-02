

package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
    private int verdictId;

    @Column(name = "verdict_date", nullable = false)
    private LocalDate verdictDate;

    @Column(name = "decision", nullable = false, columnDefinition = "TEXT")
    private String decision;

    @Column(name = "case_number", nullable = false, unique = true)
    private int caseNumber;

    @OneToOne
    @JoinColumn(
        name = "case_number",
        referencedColumnName = "case_number",
        insertable = false,
        updatable = false
    )
    private Courtcase courtcase;

    // Default constructor required by Hibernate
    public Verdict() {
    }

    // Parameterized constructor
    public Verdict(int verdictId, LocalDate verdictDate,
                   String decision, Courtcase courtcase) {

        this.verdictId = verdictId;
        this.verdictDate = verdictDate;
        this.decision = decision;
        setCourtcase(courtcase);
    }

    // Getters and Setters

    public int getVerdictId() {
        return verdictId;
    }

    public void setVerdictId(int verdictId) {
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

    public int getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(int caseNumber) {
        this.caseNumber = caseNumber;
    }

    public Courtcase getCourtcase() {
        return courtcase;
    }

    public void setCourtcase(Courtcase courtcase) {
        this.courtcase = courtcase;

        if (courtcase != null) {
            this.caseNumber = courtcase.getcnumber();
        }
    }
}
