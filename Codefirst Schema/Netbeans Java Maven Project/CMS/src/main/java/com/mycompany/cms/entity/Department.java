package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "department")
public class Department {

    @EmbeddedId
    private DepartmentId id = new DepartmentId();

    @MapsId("courtId")
    @ManyToOne(optional = false)
    @JoinColumn(name = "court_id", nullable = false)
    private Court court;

    @Column(name = "department_name", nullable = false, length = 100)
    private String departmentName;

    public Department() {
    }

    public Department(Court court, Integer departmentNumber, String departmentName) {
        this.court = court;
        this.id = new DepartmentId(null, departmentNumber);
        this.departmentName = departmentName;
    }

    public Court getCourt() {
        return court;
    }

    public void setCourt(Court court) {
        this.court = court;
    }

    public Integer getDepartmentNumber() {
        return id == null ? null : id.getDepartmentNumber();
    }

    public void setDepartmentNumber(Integer departmentNumber) {
        if (id == null) {
            id = new DepartmentId();
        }
        id.setDepartmentNumber(departmentNumber);
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    @Embeddable
    public static class DepartmentId implements Serializable {

        private static final long serialVersionUID = 1L;

        @Column(name = "court_id", nullable = false)
        private Integer courtId;

        @Column(name = "department_number", nullable = false)
        private Integer departmentNumber;

        public DepartmentId() {
        }

        public DepartmentId(Integer courtId, Integer departmentNumber) {
            this.courtId = courtId;
            this.departmentNumber = departmentNumber;
        }

        public Integer getCourtId() {
            return courtId;
        }

        public void setCourtId(Integer courtId) {
            this.courtId = courtId;
        }

        public Integer getDepartmentNumber() {
            return departmentNumber;
        }

        public void setDepartmentNumber(Integer departmentNumber) {
            this.departmentNumber = departmentNumber;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof DepartmentId)) return false;
            DepartmentId other = (DepartmentId) obj;
            return Objects.equals(courtId, other.courtId)
                    && Objects.equals(departmentNumber, other.departmentNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(courtId, departmentNumber);
        }
    }
}
