-- Sunrise Dental Clinic Management System
-- Safe reference data (no user passwords)
-- Author: Hareshkumar

USE sunrise_dental_clinic;

INSERT INTO roles (role_code, role_name, description)
VALUES
    ('ADMIN', 'Administrator', 'Full system configuration and staff management access'),
    ('RECEPTIONIST', 'Receptionist', 'Patient, appointment and billing operations'),
    ('DENTIST', 'Dentist', 'Appointment and clinical treatment access')
AS new
ON DUPLICATE KEY UPDATE
    role_name = new.role_name,
    description = new.description;

INSERT INTO treatments (
    treatment_code,
    treatment_name,
    description,
    standard_fee,
    estimated_minutes
)
VALUES
    ('CONSULT', 'Dental Consultation', 'Initial dental examination and consultation', 2500.00, 30),
    ('CLEAN', 'Scaling and Cleaning', 'Professional dental scaling and polishing', 6500.00, 45),
    ('FILL', 'Dental Filling', 'Composite dental restoration', 8500.00, 45),
    ('EXTRACT', 'Tooth Extraction', 'Standard tooth extraction procedure', 10000.00, 45),
    ('ROOT', 'Root Canal Treatment', 'Root canal treatment excluding final crown', 28000.00, 90),
    ('CROWN', 'Dental Crown', 'Standard ceramic dental crown', 45000.00, 60),
    ('WHITEN', 'Teeth Whitening', 'In-clinic teeth whitening treatment', 35000.00, 75)
AS new
ON DUPLICATE KEY UPDATE
    treatment_name = new.treatment_name,
    description = new.description,
    standard_fee = new.standard_fee,
    estimated_minutes = new.estimated_minutes,
    active = TRUE;
