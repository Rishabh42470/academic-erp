package com.academic.erp.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class JwtService {
 private final SecretKey key; private final long expiry;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expiry){
  this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); this.expiry=expiry;
 }
 public String generate(String email,String role){
  long now=System.currentTimeMillis();
  return Jwts.builder().subject(email).claim("role",role).issuedAt(new Date(now))
   .expiration(new Date(now+expiry)).signWith(key).compact();
 }
 public String subject(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();}
 public String role(String token){Object role=Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().get("role");return role==null?"USER":role.toString();}
}
