-- Execute after all migrations. Every check should return PASS.

USE sunrise_dental_clinic;

SELECT
    'required_tables' AS check_name,
    IF(COUNT(*) = 17, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM information_schema.tables
WHERE table_schema = 'sunrise_dental_clinic'
  AND table_type = 'BASE TABLE'
  AND table_name IN (
      'roles', 'users', 'patients', 'dentists', 'treatments',
      'appointments', 'bills', 'bill_items', 'audit_logs',
      'permissions', 'role_permissions', 'verification_tokens', 'user_sessions',
      'login_attempts', 'notification_events', 'privacy_consents',
      'account_closure_requests'
  );

SELECT
    'user_security_columns' AS check_name,
    IF(COUNT(*) = 7, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM information_schema.columns
WHERE table_schema = 'sunrise_dental_clinic'
  AND table_name = 'users'
  AND column_name IN (
      'phone_number', 'email_verified', 'phone_verified', 'account_status',
      'password_changed_at', 'deletion_requested_at', 'version'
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

SELECT
    'rbac_permissions' AS check_name,
    IF(COUNT(*) >= 9, 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM permissions;

SELECT
    'admin_permission_mapping' AS check_name,
    IF(COUNT(*) = (SELECT COUNT(*) FROM permissions), 'PASS', CONCAT('FAIL: found ', COUNT(*))) AS result
FROM role_permissions rp
JOIN roles r ON r.role_id = rp.role_id
WHERE r.role_code = 'ADMIN';
