USE academic_erp;
-- Demo employee and administrator accounts are inserted by DemoData.java,
-- which BCrypt-hashes the demo passwords at startup (never store plaintext passwords here).
-- Example salary payment insert for an existing employee:
INSERT INTO salary_payments
(employee_id, month, year, basic_salary, allowances, deductions, net_salary, payment_date, payment_status)
SELECT 'EMP1001', 11, 2026, 45000.00, 25000.00, 5000.00, 65000.00, '2026-11-28', 'PAID'
WHERE EXISTS (SELECT 1 FROM employees WHERE employee_id='EMP1001')
  AND NOT EXISTS (SELECT 1 FROM salary_payments WHERE employee_id='EMP1001' AND month=11 AND year=2026);
