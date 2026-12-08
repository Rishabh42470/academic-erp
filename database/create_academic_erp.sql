CREATE DATABASE IF NOT EXISTS academic_erp;
USE academic_erp;

CREATE TABLE IF NOT EXISTS employees (
  employee_id VARCHAR(30) PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL COMMENT 'BCrypt password hash; Google OAuth users still need a local account mapping',
  department VARCHAR(255),
  designation VARCHAR(255),
  role VARCHAR(20) NOT NULL DEFAULT 'USER',
  CONSTRAINT chk_employee_role CHECK (role IN ('ADMIN','USER'))
);

CREATE TABLE IF NOT EXISTS salary_payments (
  payment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id VARCHAR(30) NOT NULL,
  month INT NOT NULL,
  year INT NOT NULL,
  basic_salary DECIMAL(12,2) NOT NULL,
  allowances DECIMAL(12,2) NOT NULL DEFAULT 0,
  deductions DECIMAL(12,2) NOT NULL DEFAULT 0,
  net_salary DECIMAL(12,2) NOT NULL,
  payment_date DATE,
  payment_status VARCHAR(20) NOT NULL,
  CONSTRAINT fk_salary_employee FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
  CONSTRAINT chk_salary_month CHECK (month BETWEEN 1 AND 12),
  CONSTRAINT chk_salary_year CHECK (year BETWEEN 2000 AND 2200),
  CONSTRAINT uq_employee_salary_period UNIQUE (employee_id, year, month)
);
CREATE INDEX idx_salary_employee_period ON salary_payments(employee_id, year DESC, month DESC);
