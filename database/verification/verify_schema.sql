-- Execute after all migrations. Every check should return PASS.

USE sunrise_dental_clinic;

SELECT
    'required_tables' AS check_name,
    IF(COUNT(*) = 9, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM information_schema.tables
WHERE table_schema = 'sunrise_dental_clinic'
  AND table_type = 'BASE TABLE'
  AND table_name IN (
      'roles', 'users', 'patients', 'dentists', 'treatments',
      'appointments', 'bills', 'bill_items', 'audit_logs'
  );

SELECT
    'required_triggers' AS check_name,
    IF(COUNT(*) = 5, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM information_schema.triggers
WHERE trigger_schema = 'sunrise_dental_clinic'
  AND trigger_name IN (
      'trg_appointments_no_overlap_insert',
      'trg_appointments_no_overlap_update',
      'trg_bill_items_total_after_insert',
      'trg_bill_items_total_after_update',
      'trg_bill_items_total_after_delete'
  );

SELECT
    'reporting_views' AS check_name,
    IF(COUNT(*) = 2, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM information_schema.views
WHERE table_schema = 'sunrise_dental_clinic'
  AND table_name IN ('vw_daily_appointments', 'vw_revenue_summary');

SELECT
    'reference_roles' AS check_name,
    IF(COUNT(*) = 3, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM roles
WHERE role_code IN ('ADMIN', 'RECEPTIONIST', 'DENTIST');

SELECT
    'reference_treatments' AS check_name,
    IF(COUNT(*) >= 7, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM treatments
WHERE active = TRUE;

