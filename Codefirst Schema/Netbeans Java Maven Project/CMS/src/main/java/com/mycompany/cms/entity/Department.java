package com.mycompany.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "department")
public class Department {

    @EmbeddedId
    private DepartmentId id;

    @Column(name = "department_name", nullable = false, length = 100)
    private String departmentName;

    // Required by JPA
    public Department() {
    }

    public Department(Integer courtId, int departmentNumber, String departmentName) {
        this.id = new DepartmentId(courtId, departmentNumber);
        this.departmentName = departmentName;
    }

    public Integer getCourtId() {
        return id == null ? null : id.getCourtId();
    }

    public int getDepartmentNumber() {
        return id == null ? 0 : id.getDepartmentNumber();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setCourtId(Integer courtId) {
        if (id == null) {
            id = new DepartmentId();
        }
        id.setCourtId(courtId);
    }

    public void setDepartmentNumber(int departmentNumber) {
        if (id == null) {
            id = new DepartmentId();
        }
        id.setDepartmentNumber(departmentNumber);
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    @Embeddable
    public static class DepartmentId implements Serializable {

        @Column(name = "court_id", nullable = false)
        private Integer courtId;

        @Column(name = "department_number", nullable = false)
        private int departmentNumber;

        public DepartmentId() {
        }

        public DepartmentId(Integer courtId, int departmentNumber) {
            this.courtId = courtId;
            this.departmentNumber = departmentNumber;
        }

        public Integer getCourtId() {
            return courtId;
        }

        public void setCourtId(Integer courtId) {
            this.courtId = courtId;
        }

        public int getDepartmentNumber() {
            return departmentNumber;
        }

        public void setDepartmentNumber(int departmentNumber) {
            this.departmentNumber = departmentNumber;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof DepartmentId)) return false;
            DepartmentId other = (DepartmentId) obj;
            return departmentNumber == other.departmentNumber
                    && Objects.equals(courtId, other.courtId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(courtId, departmentNumber);
        }
    }
}
