package com.academic.erp.service;
import com.academic.erp.entity.Employee;
import com.academic.erp.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
public class CurrentEmployeeService {
 private final EmployeeRepository employees;
 public CurrentEmployeeService(EmployeeRepository employees){this.employees=employees;}
 public Employee get(){
  var auth=SecurityContextHolder.getContext().getAuthentication();
  if(auth==null || auth.getName()==null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Authentication required");
  return employees.findByEmail(auth.getName()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee account not found"));
 }
}
