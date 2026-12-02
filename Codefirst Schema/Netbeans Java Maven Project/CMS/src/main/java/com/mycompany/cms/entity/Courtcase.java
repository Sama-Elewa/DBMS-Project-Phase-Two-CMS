package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "court_case")
public class Courtcase {

    @Id
    @Column(name = "case_number", nullable = false)
    private int caseNumber;

    @Column(name = "case_type", nullable = false, length = 100)
    private String caseType;

    @Column(name = "filing_date", nullable = false)
    private LocalDate filingDate;

    @Column(name = "case_status", nullable = false, length = 100)
    private String caseStatus;

    @Column(name = "court_id", nullable = false)
    private Integer courtId;

    // Required by JPA
    public Courtcase() {
    }

    public Courtcase(int caseNumber, String caseType, LocalDate filingDate,
                     String caseStatus, Integer courtId) {
        this.caseNumber = caseNumber;
        this.caseType = caseType;
        this.filingDate = filingDate;
        this.caseStatus = caseStatus;
        this.courtId = courtId;
    }

    public int getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(int caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getCaseType() {
        return caseType;
    }

    public void setCaseType(String caseType) {
        this.caseType = caseType;
    }

    public LocalDate getFilingDate() {
        return filingDate;
    }

    public void setFilingDate(LocalDate filingDate) {
        this.filingDate = filingDate;
    }

    public String getCaseStatus() {
        return caseStatus;
    }

    public void setCaseStatus(String caseStatus) {
        this.caseStatus = caseStatus;
    }

    public Integer getCourtId() {
        return courtId;
    }

    public void setCourtId(Integer courtId) {
        this.courtId = courtId;
    }
}
