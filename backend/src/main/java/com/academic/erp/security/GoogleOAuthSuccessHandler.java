package com.academic.erp.security;
import com.academic.erp.repository.EmployeeRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;
@Component
public class GoogleOAuthSuccessHandler implements AuthenticationSuccessHandler {
 private final EmployeeRepository employees; private final JwtService jwt;
 public GoogleOAuthSuccessHandler(EmployeeRepository employees,JwtService jwt){this.employees=employees;this.jwt=jwt;}
 @Override public void onAuthenticationSuccess(HttpServletRequest request,HttpServletResponse response,Authentication authentication) throws IOException,ServletException {
  OAuth2User user=(OAuth2User)authentication.getPrincipal();
  String email=user.getAttribute("email");
  if(email==null || email.isBlank()){response.sendRedirect("http://localhost:5173/?oauthError=missing-email");return;}
  var employee=employees.findByEmail(email);
  if(employee.isEmpty()){response.sendRedirect("http://localhost:5173/?oauthError=account-not-registered");return;}
  String token=jwt.generate(email,employee.get().getRole());
  response.sendRedirect("http://localhost:5173/oauth-success?token="+java.net.URLEncoder.encode(token,java.nio.charset.StandardCharsets.UTF_8)+"&role="+employee.get().getRole());
 }
}
