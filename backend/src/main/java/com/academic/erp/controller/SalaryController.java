package com.academic.erp.controller;
import com.academic.erp.entity.SalaryPayment;
import com.academic.erp.repository.SalaryPaymentRepository;
import com.academic.erp.service.CurrentEmployeeService;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

@RestController @RequestMapping("/api/salary")
public class SalaryController {
 private final SalaryPaymentRepository payments; private final CurrentEmployeeService current;
 public SalaryController(SalaryPaymentRepository p,CurrentEmployeeService c){payments=p;current=c;}
 private List<SalaryPayment> records(){return payments.findByEmployee_EmployeeIdOrderByYearDescMonthDesc(current.get().getEmployeeId());}
 private Map<String,Object> dto(SalaryPayment p){
  Map<String,Object> result=new LinkedHashMap<>();
  result.put("paymentId",p.getPaymentId());result.put("month",p.getMonth());result.put("year",p.getYear());
  result.put("basicSalary",p.getBasicSalary());result.put("allowances",p.getAllowances());
  result.put("deductions",p.getDeductions());result.put("netSalary",p.getNetSalary());
  result.put("paymentDate",p.getPaymentDate());result.put("paymentStatus",p.getPaymentStatus());
  return result;
 }
 @GetMapping("/history") public List<Map<String,Object>> history(){return records().stream().map(this::dto).collect(Collectors.toList());}
 @GetMapping("/my-salary") public Map<String,Object> summary(){var list=records(); if(list.isEmpty()) return Map.of("monthlySalary",0,"latestPayment",0);
  var p=list.get(0); Object amount=p.getNetSalary()==null?0:p.getNetSalary();
  return Map.of("monthlySalary",amount,"latestPayment",amount,"latestMonth",p.getMonth(),"latestYear",p.getYear());}
 @GetMapping("/{id}/slip") public ResponseEntity<byte[]> slip(@PathVariable Long id) throws IOException {
  var p=payments.findByPaymentIdAndEmployee_EmployeeId(id,current.get().getEmployeeId()).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));
  var e=current.get(); ByteArrayOutputStream out=new ByteArrayOutputStream();
  try(PDDocument doc=new PDDocument()){
   PDPage page=new PDPage(); doc.addPage(page);
   try(PDPageContentStream cs=new PDPageContentStream(doc,page)){
    cs.beginText(); cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD),18); cs.newLineAtOffset(55,740); cs.showText("ACADEMIC ERP - SALARY SLIP"); cs.endText();
    String[] lines={"Employee: "+e.getName(),"Employee ID: "+e.getEmployeeId(),"Department: "+(e.getDepartment()==null?"":e.getDepartment()),"Month / Year: "+p.getMonth()+" / "+p.getYear(),"Basic salary: "+p.getBasicSalary(),"Allowances: "+p.getAllowances(),"Deductions: "+p.getDeductions(),"Net salary: "+p.getNetSalary(),"Payment date: "+p.getPaymentDate(),"Status: "+p.getPaymentStatus()};
    int y=690; for(String line:lines){cs.beginText();cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA),12);cs.newLineAtOffset(60,y);cs.showText(line);cs.endText();y-=28;}
   } doc.save(out);
  }
  return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF).header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=salary-slip-"+p.getYear()+"-"+p.getMonth()+".pdf").body(out.toByteArray());
 }
}
