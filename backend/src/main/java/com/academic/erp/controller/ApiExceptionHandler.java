package com.academic.erp.controller;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
  Map<String,String> errors=new LinkedHashMap<>();
  for(FieldError e:ex.getBindingResult().getFieldErrors()) errors.put(e.getField(),e.getDefaultMessage());
  return ResponseEntity.badRequest().body(Map.of("status",400,"error","Validation failed","fields",errors));
 }
 @ExceptionHandler(ResponseStatusException.class)
 public ResponseEntity<Map<String,Object>> status(ResponseStatusException ex){
  int code=ex.getStatusCode().value();
  return ResponseEntity.status(ex.getStatusCode()).body(Map.of("status",code,"error",ex.getReason()==null?"Request failed":ex.getReason()));
 }
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String,Object>> unexpected(Exception ex){
  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("status",500,"error","An unexpected server error occurred"));
 }
}
