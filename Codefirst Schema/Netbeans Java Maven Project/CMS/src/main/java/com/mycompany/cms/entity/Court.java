package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "court")
public class Court {
    @Id
    @Column(name = "court_id", nullable = false)
    private Integer courtId;

    @Column(name = "court_name", nullable = false, length = 100)
    private String courtName;

    @Column(name = "address", nullable = false, length = 200)
    private String address;

    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "court_type", nullable = false, length = 50)
    private String courtType;

    public Court() {
        // Required by Jakarta Persistence.
    }

    public Court(Integer courtId, String courtName, String address,
                 String city, String courtType) {
        this.courtId = courtId;
        this.courtName = courtName;
        this.address = address;
        this.city = city;
        this.courtType = courtType;
    }

    public Integer getCourtId() {
        return courtId;
    }

    public void setCourtId(Integer courtId) {
        this.courtId = courtId;
    }

    public String getCourtName() {
        return courtName;
    }

    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCourtType() {
        return courtType;
    }

    public void setCourtType(String courtType) {
        this.courtType = courtType;
    }

    @Override
    public String toString() {
        return "Court{" +
                "courtId=" + courtId +
                ", courtName='" + courtName + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", courtType='" + courtType + '\'' +
                '}';
    }
}
