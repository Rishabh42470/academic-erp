package com.academic.erp.entity;
import jakarta.persistence.*;
@Entity @Table(name="employees")
public class Employee {
 @Id @Column(name="employee_id", length=30) private String employeeId;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String email;
 @Column(nullable=false) private String password;
 private String department;
 private String designation;
 @Column(nullable=false, length=20) private String role = "USER";
 public String getEmployeeId(){return employeeId;} public void setEmployeeId(String v){employeeId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getDesignation(){return designation;} public void setDesignation(String v){designation=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
}
