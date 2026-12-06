package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "court_case")
public class CourtCase {

    @Id
    @Column(name = "case_number", nullable = false)
    private Integer caseNumber;

    @Column(name = "case_type", nullable = false, length = 100)
    private String caseType;

    @Column(name = "filing_date", nullable = false)
    private LocalDate filingDate;

    @Column(name = "case_status", nullable = false, length = 50)
    private String caseStatus;

    @ManyToOne
    @JoinColumn(name = "court_id", nullable = false)
    private Court court;

    // Required by JPA
    public CourtCase() {
    }

    public CourtCase(Integer caseNumber, String caseType, LocalDate filingDate,
                     String caseStatus, Court court) {
        this.caseNumber = caseNumber;
        this.caseType = caseType;
        this.filingDate = filingDate;
        this.caseStatus = caseStatus;
        this.court = court;
    }

    public Integer getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(Integer caseNumber) {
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

    
    public Court getCourt() {
        return court;
    }

    public void setCourt(Court court) {
        this.court = court;
    }
}
