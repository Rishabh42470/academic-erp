package com.academic.erp.config;
import com.academic.erp.entity.*;
import com.academic.erp.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;
import java.time.LocalDate;
@Configuration
public class DemoData {
 @Bean CommandLineRunner seed(EmployeeRepository employees,SalaryPaymentRepository payments,PasswordEncoder encoder){
  return args->{
   if(employees.findByEmail("admin@erp.com").isEmpty()){
    Employee a=new Employee(); a.setEmployeeId("ADM1001");a.setName("Demo Admin");a.setEmail("admin@erp.com");
    a.setPassword(encoder.encode("Admin@123"));a.setDepartment("Administration");a.setDesignation("ERP Administrator");a.setRole("ADMIN");employees.save(a);
   }
   Employee e=employees.findByEmail("employee@erp.com").orElseGet(()->{
    Employee x=new Employee(); x.setEmployeeId("EMP1001");x.setName("Demo Employee");x.setEmail("employee@erp.com");
    x.setPassword(encoder.encode("Password@123"));x.setDepartment("Computer Science");x.setDesignation("Assistant Professor");x.setRole("USER");return employees.save(x);
   });
   if(e.getRole()==null || e.getRole().isBlank()){e.setRole("USER");employees.save(e);}
   if(payments.findByEmployee_EmployeeIdOrderByYearDescMonthDesc(e.getEmployeeId()).isEmpty()){
    int[][] months={{11,2026},{10,2026},{9,2026},{8,2026},{7,2026}};
    for(int[] m:months){SalaryPayment p=new SalaryPayment();p.setEmployee(e);p.setMonth(m[0]);p.setYear(m[1]);p.setBasicSalary(new BigDecimal("45000.00"));p.setAllowances(new BigDecimal("25000.00"));p.setDeductions(new BigDecimal("5000.00"));p.setNetSalary(new BigDecimal("65000.00"));p.setPaymentDate(LocalDate.of(m[1],m[0],28));p.setPaymentStatus("PAID");payments.save(p);}
   }
  };
 }
}
