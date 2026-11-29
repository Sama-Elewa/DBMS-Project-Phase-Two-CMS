/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courtbd;

public class Litigant {
    private int l_id;
    private String firstname;
    private String lastname;
    private String position;
    private String financial_status;
    private String litigant_location;
    private String psychological_status;
    private String role;
    private String criminal_record;
    private String contact_info;
    private String address;
    private int age;
    private String lssn;
    
    public Litigant(String fname,String lname,String lposition,String financial_stat,String lcriminal_record ,String l_location,String l_psychological_status,String l_role,String l_contact_info,String l_address,String ssn,int l_age ,int lit_id){
        firstname=fname;
        lastname=lname;
        position=lposition;
        financial_status=financial_stat;
        litigant_location=l_location;
        psychological_status=l_psychological_status;
        role=l_role;
        contact_info=l_contact_info;
        address=l_address;
        lssn=ssn;
        age=l_age;
        l_id=lit_id;
        criminal_record=lcriminal_record;
    }
     public String getfname(){
        return firstname;
    }
     public String getlname(){
        return lastname;
    }
      public String getposition(){
        return position;
    }
      public String getfinancial_stat(){
        return financial_status;
    }
      public String getlitigantlocation(){
        return litigant_location;
    }
      public String getpsychological_status(){
        return psychological_status;
    }
     public String getrole(){
        return role;
    }
     public String getcont_info(){
        return contact_info;
    }
     public String getadrress(){
        return address;
    }
     public int getage(){
        return age;
    }
     public String lssn(){
        return lssn;
    }
     public int getid(){
        return l_id;
    }
    public String getcriminalrecord(){
        return criminal_record;
    }
                  
    public void  setfname (String n){
      firstname=n ;
    }

     public void  setlname(String l){
     lastname=l;
    }
      public void setposition(String p){
       position=p;
    }
      public void setfinancial_stat(String f){
         financial_status=f;
    }
      public void setlitigantlocation(String l){
         litigant_location=l;
    }
      public void setpsychological_status(String psy){
         psychological_status=psy;
    }
     public void setrole(String r){
         role=r;
    }
     public void setcont_info(String con_info){
         contact_info=con_info;
    }
     public void setadrress(String add){
         address=add;
    }
     public void setage(int lage){
         age=lage;
    }
     public void setlssn(String ssn){
         lssn=ssn;
    }
     public void setid(int id){
         l_id=id;
    }
    public void setcriminalrecord(String crim_rec){
         criminal_record=crim_rec;
    }
                  
}
