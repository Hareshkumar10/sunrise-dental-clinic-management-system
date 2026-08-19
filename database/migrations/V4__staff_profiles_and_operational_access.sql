-- Sunrise Dental Clinic Management System
-- Staff profiles, optional dentist accounts and operational access control
-- Author: Hareshkumar

USE sunrise_dental_clinic;

CREATE TABLE staff_profiles (
    staff_profile_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NOT NULL,
    staff_number VARCHAR(20) NOT NULL,
    first_name VARCHAR(60) NOT NULL,
    last_name VARCHAR(60) NOT NULL,
    nic_number VARCHAR(20) NULL,
    date_of_birth DATE NULL,
    gender VARCHAR(20) NULL,
    address_line1 VARCHAR(160) NULL,
    address_line2 VARCHAR(160) NULL,
    city VARCHAR(80) NOT NULL DEFAULT 'Colombo',
    emergency_contact_name VARCHAR(120) NULL,
    emergency_contact_number VARCHAR(20) NULL,
    job_title VARCHAR(80) NULL,
    joined_date DATE NULL,
    profile_photo_path VARCHAR(255) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (staff_profile_id),
    CONSTRAINT uq_staff_profiles_user UNIQUE (user_id),
    CONSTRAINT uq_staff_profiles_number UNIQUE (staff_number),
    CONSTRAINT uq_staff_profiles_nic UNIQUE (nic_number),
    CONSTRAINT fk_staff_profiles_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_staff_profiles_gender CHECK (
        gender IS NULL OR gender IN ('MALE', 'FEMALE', 'OTHER', 'PREFER_NOT_TO_SAY')
    ),
    CONSTRAINT chk_staff_profiles_emergency_phone CHECK (
        emergency_contact_number IS NULL OR CHAR_LENGTH(emergency_contact_number) BETWEEN 7 AND 20
    )
) ENGINE = InnoDB;

CREATE INDEX idx_staff_profiles_name ON staff_profiles (last_name, first_name);
CREATE INDEX idx_staff_profiles_city ON staff_profiles (city);

ALTER TABLE dentists
    ADD COLUMN user_id BIGINT UNSIGNED NULL AFTER dentist_id,
    ADD CONSTRAINT uq_dentists_user UNIQUE (user_id),
    ADD CONSTRAINT fk_dentists_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE SET NULL;

INSERT INTO permissions (permission_code, permission_name, description)
VALUES
    ('DASHBOARD_VIEW', 'View dashboard', 'View role-appropriate dashboard information'),
    ('APPOINTMENT_READ', 'View appointments', 'View permitted appointment records'),
    ('APPOINTMENT_CREATE', 'Create appointments', 'Register a new appointment'),
    ('APPOINTMENT_UPDATE', 'Update appointments', 'Edit permitted appointment information'),
    ('APPOINTMENT_CANCEL', 'Cancel appointments', 'Cancel an appointment with a reason'),
    ('PATIENT_READ', 'View patients', 'View permitted patient records'),
    ('PATIENT_CREATE', 'Create patients', 'Register a new patient'),
    ('PATIENT_UPDATE', 'Update patients', 'Edit permitted patient information'),
    ('BILL_READ', 'View bills', 'View billing information'),
    ('BILL_CREATE', 'Create bills', 'Calculate and issue bills'),
    ('BILL_PAYMENT_RECORD', 'Record payments', 'Record an approved patient payment'),
    ('BILL_PRINT', 'Print receipts', 'Print or export a patient receipt'),
    ('REPORT_OPERATIONAL_READ', 'View operational reports', 'View appointment and workload reports'),
    ('REPORT_FINANCIAL_READ', 'View financial reports', 'View revenue and outstanding-payment reports'),
    ('CLINICAL_NOTES_READ', 'View clinical notes', 'View notes for assigned patients'),
    ('CLINICAL_NOTES_UPDATE', 'Update clinical notes', 'Maintain notes for assigned patients')
AS new
ON DUPLICATE KEY UPDATE
    permission_name = new.permission_name,
    description = new.description;

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r
CROSS JOIN permissions p
WHERE r.role_code = 'ADMIN'
ON DUPLICATE KEY UPDATE granted_at = role_permissions.granted_at;

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r
JOIN permissions p ON p.permission_code IN (
    'PROFILE_SELF_READ', 'PROFILE_SELF_UPDATE', 'DASHBOARD_VIEW',
    'APPOINTMENT_READ', 'APPOINTMENT_CREATE', 'APPOINTMENT_UPDATE', 'APPOINTMENT_CANCEL',
    'PATIENT_READ', 'PATIENT_CREATE', 'PATIENT_UPDATE',
    'BILL_READ', 'BILL_CREATE', 'BILL_PAYMENT_RECORD', 'BILL_PRINT',
    'REPORT_OPERATIONAL_READ'
)
WHERE r.role_code = 'RECEPTIONIST'
ON DUPLICATE KEY UPDATE granted_at = role_permissions.granted_at;

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r
JOIN permissions p ON p.permission_code IN (
    'PROFILE_SELF_READ', 'PROFILE_SELF_UPDATE', 'DASHBOARD_VIEW',
    'APPOINTMENT_READ', 'PATIENT_READ', 'REPORT_OPERATIONAL_READ',
    'CLINICAL_NOTES_READ', 'CLINICAL_NOTES_UPDATE'
)
WHERE r.role_code = 'DENTIST'
ON DUPLICATE KEY UPDATE granted_at = role_permissions.granted_at;
