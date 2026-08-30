USE sunrise_dental_clinic;

INSERT INTO roles (role_id, role_code, role_name) VALUES
(1, 'ADMIN', 'Administrator'),
(2, 'RECEPTIONIST', 'Receptionist'),
(3, 'DENTIST', 'Dentist'),
(4, 'CASHIER', 'Cashier');

INSERT INTO users
(user_id, role_id, username, password_hash, full_name, email, account_status, active)
VALUES
(1, 1, 'admin', '$2a$12$9MzOSsFrrzur.hRMI7C8bOjzklG/IFJbCp7UQ4FD4A2KH/tpyua6e',
 'System Administrator', 'admin@sunrisedental.local', 'ACTIVE', TRUE),
(2, 2, 'rperera', '$2a$12$Jj1E2a/4qjDbyScw7si.8.AlcwJym6qDpmZmTLDP5rl3q/.g5fesi',
 'Ruwani Perera', 'ruwani@example.com', 'ACTIVE', TRUE),
(3, 3, 'dsilva', '$2a$12$Jj1E2a/4qjDbyScw7si.8.AlcwJym6qDpmZmTLDP5rl3q/.g5fesi',
 'Dr. Nimal Silva', 'nimal@example.com', 'ACTIVE', TRUE),
(4, 4, 'kfernando', '$2a$12$Jj1E2a/4qjDbyScw7si.8.AlcwJym6qDpmZmTLDP5rl3q/.g5fesi',
 'Kasuni Fernando', 'kasuni@example.com', 'ACTIVE', TRUE);

INSERT INTO patients
(patient_id, patient_number, first_name, last_name, date_of_birth, gender,
 address_line1, city, contact_number, email)
VALUES
(1, 'PT-0248', 'Nadeesha', 'Perera', '1993-06-14', 'FEMALE', '14 Lake Road', 'Colombo', '0772345678', 'nadeesha@example.com'),
(2, 'PT-0247', 'Kamal', 'Fernando', '1985-11-02', 'MALE', '22 Temple Lane', 'Colombo', '0718764321', 'kamal@example.com'),
(3, 'PT-0246', 'Ishara', 'Jayasinghe', '2000-03-27', 'FEMALE', '8 Park Avenue', 'Colombo', '0765550198', NULL),
(4, 'PT-0245', 'Amal', 'Rodrigo', '1978-09-09', 'MALE', '41 Galle Road', 'Colombo', '0759081224', 'amal@example.com'),
(5, 'PT-0244', 'Tharushi', 'Silva', '1996-01-21', 'FEMALE', '17 Flower Road', 'Colombo', '0724408136', 'tharushi@example.com');

INSERT INTO dentists
(dentist_id, user_id, dentist_code, full_name, specialization, registration_number,
 email, consultation_fee)
VALUES
(1, 3, 'DEN-001', 'Dr. Nimal Silva', 'General Dentistry', 'SLDC-1001', 'nimal@example.com', 2500.00),
(2, NULL, 'DEN-002', 'Dr. Malith Perera', 'Endodontics', 'SLDC-1002', 'malith@example.com', 3000.00),
(3, NULL, 'DEN-003', 'Dr. Sachini Fernando', 'Cosmetic Dentistry', 'SLDC-1003', 'sachini@example.com', 3000.00);

INSERT INTO treatments
(treatment_id, treatment_code, treatment_name, description, standard_fee, estimated_minutes)
VALUES
(1, 'CONSULT', 'Dental Consultation', 'Dental examination and consultation', 2500.00, 30),
(2, 'CLEAN', 'Scaling and Cleaning', 'Dental scaling and polishing', 6500.00, 45),
(3, 'FILL', 'Dental Filling', 'Composite dental filling', 8500.00, 45),
(4, 'EXTRACT', 'Tooth Extraction', 'Standard tooth extraction', 10000.00, 45),
(5, 'ROOT', 'Root Canal Treatment', 'Root canal treatment', 28000.00, 90);

INSERT INTO appointments
(appointment_id, appointment_number, patient_id, dentist_id, primary_treatment_id,
 scheduled_start, scheduled_end, status, reason, created_by)
VALUES
(1, 'APT-1024', 1, 1, 1, '2026-08-22 09:00:00', '2026-08-22 09:30:00', 'CONFIRMED', 'Routine check-up', 2),
(2, 'APT-1025', 2, 2, 2, '2026-08-22 10:30:00', '2026-08-22 11:15:00', 'CHECKED_IN', 'Cleaning', 2),
(3, 'APT-1026', 3, 1, 5, '2026-08-22 13:00:00', '2026-08-22 14:30:00', 'SCHEDULED', 'Root canal', 2),
(4, 'APT-1027', 4, 3, 1, '2026-08-22 15:30:00', '2026-08-22 16:00:00', 'SCHEDULED', 'Consultation', 2);

INSERT INTO clinical_records
(clinical_record_id, appointment_id, patient_id, dentist_id, findings, treatment_notes,
 prescription, follow_up_date, follow_up_advice, record_status, created_by, completed_at)
VALUES
(1, 1, 1, 1, 'Mild plaque accumulation.', 'Oral examination completed.',
 'Mouthwash twice daily for 7 days.', '2026-09-22', 'Review oral hygiene.',
 'COMPLETED', 3, '2026-08-22 09:35:00');

INSERT INTO bills
(bill_id, bill_number, appointment_id, consultation_fee, treatment_subtotal,
 discount_amount, total_amount, amount_paid, payment_status, payment_method, issued_by, issued_at)
VALUES
(1, 'INV-2026-0841', 1, 0.00, 2500.00, 0.00, 2500.00, 2500.00, 'PAID', 'CASH', 4, '2026-08-22 09:40:00');

INSERT INTO bill_items
(bill_id, treatment_id, description, quantity, unit_price)
VALUES
(1, 1, 'Dental Consultation', 1, 2500.00);

INSERT INTO payments
(payment_id, receipt_number, bill_id, amount, payment_method, payment_status, paid_by, paid_at)
VALUES
(1, 'RCT-2026-0841', 1, 2500.00, 'CASH', 'COMPLETED', 4, '2026-08-22 09:41:00');
