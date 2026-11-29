/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courtbd;

public class Department {
    private String departmentName;
    private int departmentNumber;
    public Department(String name,int num){
        departmentName=name;
        departmentNumber=num;
    }
     public void setdname(String n){
         departmentName=n;
    }
    public void etdnumber(int num){
         departmentNumber=num;
    }
    public String getdname(){
        return departmentName;
    }
    public int getdnumber(){
        return departmentNumber;
    }
}
