package com.academic.erp.controller;
import com.academic.erp.repository.EmployeeRepository;
import com.academic.erp.repository.SalaryPaymentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final EmployeeRepository employees; private final SalaryPaymentRepository payments;
 public AdminController(EmployeeRepository employees,SalaryPaymentRepository payments){this.employees=employees;this.payments=payments;}
 @GetMapping("/overview") public Map<String,Long> overview(){
  return Map.of("employeeAccounts",employees.count(),"salaryPaymentRecords",payments.count());
 }
}
