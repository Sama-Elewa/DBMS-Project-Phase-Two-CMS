/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cms.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "department")
public class Department {
    @Id
    @Column(name = "department_number", nullable = false)
    private int departmentNumber;
    @Column(name = "department_name", nullable = false,unique=true,length=100)
    private String departmentName;
    public Department(String name,int num){
        departmentName=name;
        departmentNumber=num;
    }
     public void setdname(String n){
         departmentName=n;
    }
    public void setdnumber(int num){
         departmentNumber=num;
    }
    public String getdname(){
        return departmentName;
    }
    public int getdnumber(){
        return departmentNumber;
    }

}
