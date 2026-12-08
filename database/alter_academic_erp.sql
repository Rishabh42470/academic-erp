USE academic_erp;
-- Apply to databases created by the earlier project version.
ALTER TABLE employees ADD COLUMN IF NOT EXISTS role VARCHAR(20) NOT NULL DEFAULT 'USER';
UPDATE employees SET role='USER' WHERE role IS NULL OR role='';
