package com.academic.erp.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="salary_payments")
public class SalaryPayment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long paymentId;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="employee_id", nullable=false) private Employee employee;
 private int month;
 private int year;
 private BigDecimal basicSalary;
 private BigDecimal allowances;
 private BigDecimal deductions;
 private BigDecimal netSalary;
 private LocalDate paymentDate;
 private String paymentStatus;
 public Long getPaymentId(){return paymentId;} public void setPaymentId(Long v){paymentId=v;}
 public Employee getEmployee(){return employee;} public void setEmployee(Employee v){employee=v;}
 public int getMonth(){return month;} public void setMonth(int v){month=v;}
 public int getYear(){return year;} public void setYear(int v){year=v;}
 public BigDecimal getBasicSalary(){return basicSalary;} public void setBasicSalary(BigDecimal v){basicSalary=v;}
 public BigDecimal getAllowances(){return allowances;} public void setAllowances(BigDecimal v){allowances=v;}
 public BigDecimal getDeductions(){return deductions;} public void setDeductions(BigDecimal v){deductions=v;}
 public BigDecimal getNetSalary(){return netSalary;} public void setNetSalary(BigDecimal v){netSalary=v;}
 public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate v){paymentDate=v;}
 public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
}
