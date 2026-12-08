package com.academic.erp.controller;
import com.academic.erp.dto.LoginRequest;
import com.academic.erp.repository.EmployeeRepository;
import com.academic.erp.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final EmployeeRepository employees; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(EmployeeRepository e,PasswordEncoder p,JwtService j){employees=e;encoder=p;jwt=j;}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req){
  var employee=employees.findByEmail(req.email()).orElse(null);
  if(employee==null || !encoder.matches(req.password(),employee.getPassword())) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","Invalid email or password"));
  return ResponseEntity.ok(Map.of("token",jwt.generate(employee.getEmail(),employee.getRole()),"role",employee.getRole()));
 }
}
