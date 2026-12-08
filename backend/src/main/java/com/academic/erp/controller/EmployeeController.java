package com.academic.erp.controller;
import com.academic.erp.service.CurrentEmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/employees")
public class EmployeeController {
 private final CurrentEmployeeService current;
 public EmployeeController(CurrentEmployeeService c){current=c;}
 @GetMapping("/me") public Map<String,Object> me(){var e=current.get(); return Map.of("employeeId",e.getEmployeeId(),"name",e.getName(),"email",e.getEmail(),"department",e.getDepartment()==null?"":e.getDepartment(),"designation",e.getDesignation()==null?"":e.getDesignation());}
}
