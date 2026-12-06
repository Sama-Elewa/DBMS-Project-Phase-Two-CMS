package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(
    name = "hearing",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_hearing_room_schedule",
        columnNames = {
            "court_id",
            "room_number",
            "hearing_date",
            "hearing_time"
        }
    )
)
public class Hearing {

    @Id
    @Column(name = "hearing_id", nullable = false)
    private Integer hearingId;

    @Column(name = "hearing_date", nullable = false)
    private LocalDate hearingDate;

    @Column(name = "hearing_time", nullable = false)
    private LocalTime hearingTime;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @ManyToOne
    @JoinColumn(name = "case_number", nullable = false)
    private CourtCase courtCase;

    @ManyToOne(optional = false)
    @JoinColumns({
        @JoinColumn(name = "court_id", referencedColumnName = "court_id", nullable = false),
        @JoinColumn(name = "room_number", referencedColumnName = "room_number", nullable = false)
    })
    private CourtRoom room;

    public Hearing() {
    }

    public Hearing(Integer hearingId, LocalDate hearingDate,
                   LocalTime hearingTime, String status,
                   CourtCase courtCase, CourtRoom room) {
        this.hearingId = hearingId;
        this.hearingDate = hearingDate;
        this.hearingTime = hearingTime;
        this.status = status;
        this.courtCase = courtCase;
        this.room = room;
    }

    public Integer getHearingId() {
        return hearingId;
    }

    public void setHearingId(Integer hearingId) {
        this.hearingId = hearingId;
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

    public CourtCase getCourtCase() {
        return courtCase;
    }

    public void setCourtCase(CourtCase courtCase) {
        this.courtCase = courtCase;
    }

    public CourtRoom getRoom() {
        return room;
    }

    public void setRoom(CourtRoom room) {
        this.room = room;
    }
}
