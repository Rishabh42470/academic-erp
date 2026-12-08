package com.academic.erp.repository;
import com.academic.erp.entity.SalaryPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface SalaryPaymentRepository extends JpaRepository<SalaryPayment,Long> {
 List<SalaryPayment> findByEmployee_EmployeeIdOrderByYearDescMonthDesc(String employeeId);
 Optional<SalaryPayment> findByPaymentIdAndEmployee_EmployeeId(Long paymentId,String employeeId);
}
