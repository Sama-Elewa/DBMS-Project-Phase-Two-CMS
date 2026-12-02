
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
@Table(name = "court_room")
@IdClass(CourtRoom.CourtRoomId.class)
public class CourtRoom {

    @Id
    @ManyToOne
    @JoinColumn(name = "court_id", nullable = false)
    private Court court;

    @Id
    @Column(name = "room_number", nullable = false)
    private Integer roomNumber;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    public CourtRoom() {
        // Required by Jakarta Persistence.
    }

    public CourtRoom(Court court, Integer roomNumber, Integer capacity) {
        this.court = court;
        this.roomNumber = roomNumber;
        this.capacity = capacity;
    }

    public Court getCourt() {
        return court;
    }

    public void setCourt(Court court) {
        this.court = court;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "CourtRoom{" +
                "courtId=" + (court != null ? court.getCourtId() : null) +
                ", roomNumber=" + roomNumber +
                ", capacity=" + capacity +
                '}';
    }

    public static class CourtRoomId implements Serializable {
        private Integer court;
        private Integer roomNumber;

        public CourtRoomId() {
        }

        public CourtRoomId(Integer court, Integer roomNumber) {
            this.court = court;
            this.roomNumber = roomNumber;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof CourtRoomId that)) return false;
            return Objects.equals(court, that.court) &&
                   Objects.equals(roomNumber, that.roomNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(court, roomNumber);
        }
    }
}