package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "hearing")
public class Hearing {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "hearing_id")
private Integer hearingId;

@ManyToOne
@JoinColumn(name = "case_number", nullable = false)
private Courtcase courtCase;

@ManyToOne
@JoinColumn(name = "court_room_id")
private CourtRoom courtRoom;

@Column(name = "hearing_date", nullable = false)
private LocalDate hearingDate;

@Column(name = "hearing_time")
private LocalTime hearingTime;

@Column(name = "status", length = 50)
private String status;

@Column(name = "notes", length = 300)
private String notes;

public Hearing() {
}

public Hearing(Courtcase courtCase, CourtRoom courtRoom, LocalDate hearingDate,
               LocalTime hearingTime, String status, String notes) {
    this.courtCase = courtCase;
    this.courtRoom = courtRoom;
    this.hearingDate = hearingDate;
    this.hearingTime = hearingTime;
    this.status = status;
    this.notes = notes;
}

public Integer getHearingId() {
    return hearingId;
}

public void setHearingId(Integer hearingId) {
    this.hearingId = hearingId;
}

public Courtcase getCourtCase() {
    return courtCase;
}

public void setCourtCase(Courtcase courtCase) {
    this.courtCase = courtCase;
}

public CourtRoom getCourtRoom() {
    return courtRoom;
}

public void setCourtRoom(CourtRoom courtRoom) {
    this.courtRoom = courtRoom;
}

public LocalDate getHearingDate() {
    return hearingDate;
}

public void setHearingDate(LocalDate hearingDate) {
    this.hearingDate = hearingDate;
}

public LocalTime getHearingTime() {
    return hearingTime;
}

public void setHearingTime(LocalTime hearingTime) {
    this.hearingTime = hearingTime;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

public String getNotes() {
    return notes;
}

public void setNotes(String notes) {
    this.notes = notes;
}

@Override
public String toString() {
    return "Hearing{" +
            "hearingId=" + hearingId +
            ", caseNumber=" + (courtCase != null ? courtCase.getCaseNumber() : null) +
            ", hearingDate=" + hearingDate +
            ", status='" + status + '\'' +
            '}';
}
}
