/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cms.entity;
import java.time.LocalDate;       //to enter date as y-m-d
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "Courtcase")
public class Courtcase {
    @Id
    @Column(name = "CaseNumber", nullable = false)
    private int caseNumber;
    @Column(name = "Filingdate", nullable = false)
    private LocalDate filingdate;
    @Column(name = "CaseType", nullable = false,length=100)
    private String caseType;
    @Column(name = "CaseSatus", nullable = false,length=100)
    private String caseSatus;
    public Courtcase (int num,LocalDate date,String type,String status){
        caseNumber=num;
        filingdate=date;
        caseType=type;
        caseSatus=status;
    }
    public int getcnumber(){
        return caseNumber;
    }
    public LocalDate getfilingdate(){
        return filingdate;
    }
    public String getctype(){
        return caseType;
    }
    public String getcstatus(){
        return caseSatus;
    }
    public void setcnumber(int n){
         caseNumber=n;
    }
    public void setfilingdate(LocalDate ld){
         filingdate=ld;
    }
    public void setctype(String t){
         caseType=t;
    }
    public void setcstatus(String s){
         caseSatus=s;
    }
  
}
