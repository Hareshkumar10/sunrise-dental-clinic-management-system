USE sunrise_dental_clinic;

SELECT
  'connection' AS check_name,
  DATABASE() AS result;

SELECT
  'base_tables' AS check_name,
  COUNT(*) AS result
FROM
  information_schema.tables
WHERE
  table_schema = DATABASE()
  AND table_type = 'BASE TABLE';

SELECT
  'roles' AS check_name,
  COUNT(*) AS result
FROM
  roles;

SELECT
  'users' AS check_name,
  COUNT(*) AS result
FROM
  users;

SELECT
  'patients' AS check_name,
  COUNT(*) AS result
FROM
  patients;

SELECT
  'dentists' AS check_name,
  COUNT(*) AS result
FROM
  dentists;

SELECT
  'appointments' AS check_name,
  COUNT(*) AS result
FROM
  appointments;

SELECT
  'clinical_records' AS check_name,
  COUNT(*) AS result
FROM
  clinical_records;

SELECT
  'bills' AS check_name,
  COUNT(*) AS result
FROM
  bills;

SELECT
  'bill_items' AS check_name,
  COUNT(*) AS result
FROM
  bill_items;

SELECT
  'payments' AS check_name,
  COUNT(*) AS result
FROM
  payments;

SELECT
  'pending_requests' AS check_name,
  COUNT(*) AS result
FROM
  account_requests
WHERE
  request_status = 'PENDING';

SELECT
  a.appointment_number,
  p.patient_number,
  CONCAT(p.first_name, ' ', p.last_name) patient,
  d.full_name dentist,
  a.scheduled_start,
  a.status
FROM
  appointments a
  JOIN patients p ON p.patient_id = a.patient_id
  JOIN dentists d ON d.dentist_id = a.dentist_id
ORDER BY
  a.scheduled_start;
