-- Sunrise Dental Clinic Management System
-- Initial MySQL 8.0 schema
-- Author: Hareshkumar

CREATE DATABASE IF NOT EXISTS sunrise_dental_clinic
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE sunrise_dental_clinic;

CREATE TABLE IF NOT EXISTS roles (
    role_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    role_code VARCHAR(30) NOT NULL,
    role_name VARCHAR(60) NOT NULL,
    description VARCHAR(255) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (role_id),
    CONSTRAINT uq_roles_code UNIQUE (role_code),
    CONSTRAINT uq_roles_name UNIQUE (role_name)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    role_id BIGINT UNSIGNED NOT NULL,
    username VARCHAR(50) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    failed_login_attempts SMALLINT UNSIGNED NOT NULL DEFAULT 0,
    locked_until DATETIME NULL,
    last_login_at DATETIME NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id),
    CONSTRAINT uq_users_username UNIQUE (username),
    CONSTRAINT uq_users_email UNIQUE (email),
    CONSTRAINT fk_users_role FOREIGN KEY (role_id)
        REFERENCES roles (role_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_users_failed_logins CHECK (failed_login_attempts <= 20)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS patients (
    patient_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    patient_number VARCHAR(20) NOT NULL,
    first_name VARCHAR(60) NOT NULL,
    last_name VARCHAR(60) NOT NULL,
    date_of_birth DATE NULL,
    gender VARCHAR(20) NULL,
    address_line1 VARCHAR(160) NOT NULL,
    address_line2 VARCHAR(160) NULL,
    city VARCHAR(80) NOT NULL DEFAULT 'Colombo',
    contact_number VARCHAR(20) NOT NULL,
    email VARCHAR(160) NULL,
    emergency_contact_name VARCHAR(120) NULL,
    emergency_contact_number VARCHAR(20) NULL,
    medical_notes TEXT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (patient_id),
    CONSTRAINT uq_patients_number UNIQUE (patient_number),
    CONSTRAINT chk_patients_contact CHECK (CHAR_LENGTH(contact_number) BETWEEN 7 AND 20),
    CONSTRAINT chk_patients_gender CHECK (
        gender IS NULL OR gender IN ('MALE', 'FEMALE', 'OTHER', 'PREFER_NOT_TO_SAY')
    )
) ENGINE = InnoDB;

CREATE INDEX idx_patients_name ON patients (last_name, first_name);
CREATE INDEX idx_patients_contact ON patients (contact_number);

CREATE TABLE IF NOT EXISTS dentists (
    dentist_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    dentist_code VARCHAR(20) NOT NULL,
    full_name VARCHAR(120) NOT NULL,
    specialization VARCHAR(100) NULL,
    registration_number VARCHAR(50) NOT NULL,
    contact_number VARCHAR(20) NULL,
    email VARCHAR(160) NULL,
    consultation_fee DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (dentist_id),
    CONSTRAINT uq_dentists_code UNIQUE (dentist_code),
    CONSTRAINT uq_dentists_registration UNIQUE (registration_number),
    CONSTRAINT uq_dentists_email UNIQUE (email),
    CONSTRAINT chk_dentists_fee CHECK (consultation_fee >= 0)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS treatments (
    treatment_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    treatment_code VARCHAR(20) NOT NULL,
    treatment_name VARCHAR(120) NOT NULL,
    description VARCHAR(500) NULL,
    standard_fee DECIMAL(10, 2) NOT NULL,
    estimated_minutes SMALLINT UNSIGNED NOT NULL DEFAULT 30,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (treatment_id),
    CONSTRAINT uq_treatments_code UNIQUE (treatment_code),
    CONSTRAINT uq_treatments_name UNIQUE (treatment_name),
    CONSTRAINT chk_treatments_fee CHECK (standard_fee >= 0),
    CONSTRAINT chk_treatments_duration CHECK (estimated_minutes BETWEEN 5 AND 480)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS appointments (
    appointment_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    appointment_number VARCHAR(24) NOT NULL,
    patient_id BIGINT UNSIGNED NOT NULL,
    dentist_id BIGINT UNSIGNED NOT NULL,
    primary_treatment_id BIGINT UNSIGNED NULL,
    scheduled_start DATETIME NOT NULL,
    scheduled_end DATETIME NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
    reason VARCHAR(500) NULL,
    clinical_notes TEXT NULL,
    cancellation_reason VARCHAR(255) NULL,
    created_by BIGINT UNSIGNED NOT NULL,
    updated_by BIGINT UNSIGNED NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (appointment_id),
    CONSTRAINT uq_appointments_number UNIQUE (appointment_number),
    CONSTRAINT fk_appointments_patient FOREIGN KEY (patient_id)
        REFERENCES patients (patient_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_appointments_dentist FOREIGN KEY (dentist_id)
        REFERENCES dentists (dentist_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_appointments_treatment FOREIGN KEY (primary_treatment_id)
        REFERENCES treatments (treatment_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL,
    CONSTRAINT fk_appointments_created_by FOREIGN KEY (created_by)
        REFERENCES users (user_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_appointments_updated_by FOREIGN KEY (updated_by)
        REFERENCES users (user_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL,
    CONSTRAINT chk_appointments_times CHECK (scheduled_end > scheduled_start),
    CONSTRAINT chk_appointments_status CHECK (
        status IN ('SCHEDULED', 'CONFIRMED', 'CHECKED_IN', 'IN_PROGRESS',
                   'COMPLETED', 'CANCELLED', 'NO_SHOW')
    )
) ENGINE = InnoDB;

CREATE INDEX idx_appointments_patient_date
    ON appointments (patient_id, scheduled_start);
CREATE INDEX idx_appointments_dentist_schedule
    ON appointments (dentist_id, scheduled_start, scheduled_end);
CREATE INDEX idx_appointments_status_date
    ON appointments (status, scheduled_start);

CREATE TABLE IF NOT EXISTS bills (
    bill_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    bill_number VARCHAR(24) NOT NULL,
    appointment_id BIGINT UNSIGNED NOT NULL,
    consultation_fee DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    treatment_subtotal DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    discount_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    total_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    amount_paid DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    payment_status VARCHAR(20) NOT NULL DEFAULT 'UNPAID',
    payment_method VARCHAR(20) NULL,
    issued_by BIGINT UNSIGNED NOT NULL,
    issued_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (bill_id),
    CONSTRAINT uq_bills_number UNIQUE (bill_number),
    CONSTRAINT uq_bills_appointment UNIQUE (appointment_id),
    CONSTRAINT fk_bills_appointment FOREIGN KEY (appointment_id)
        REFERENCES appointments (appointment_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_bills_issued_by FOREIGN KEY (issued_by)
        REFERENCES users (user_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_bills_values CHECK (
        consultation_fee >= 0 AND treatment_subtotal >= 0 AND
        discount_amount >= 0 AND total_amount >= 0 AND amount_paid >= 0
    ),
    CONSTRAINT chk_bills_discount CHECK (
        discount_amount <= consultation_fee + treatment_subtotal
    ),
    CONSTRAINT chk_bills_paid CHECK (amount_paid <= total_amount),
    CONSTRAINT chk_bills_status CHECK (
        payment_status IN ('UNPAID', 'PARTIALLY_PAID', 'PAID', 'VOID')
    ),
    CONSTRAINT chk_bills_method CHECK (
        payment_method IS NULL OR payment_method IN ('CASH', 'CARD', 'BANK_TRANSFER', 'OTHER')
    )
) ENGINE = InnoDB;

CREATE INDEX idx_bills_issued_at ON bills (issued_at);
CREATE INDEX idx_bills_payment_status ON bills (payment_status);

CREATE TABLE IF NOT EXISTS bill_items (
    bill_item_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    bill_id BIGINT UNSIGNED NOT NULL,
    treatment_id BIGINT UNSIGNED NULL,
    description VARCHAR(180) NOT NULL,
    quantity SMALLINT UNSIGNED NOT NULL DEFAULT 1,
    unit_price DECIMAL(10, 2) NOT NULL,
    line_total DECIMAL(10, 2)
        GENERATED ALWAYS AS (quantity * unit_price) STORED,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (bill_item_id),
    CONSTRAINT fk_bill_items_bill FOREIGN KEY (bill_id)
        REFERENCES bills (bill_id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_bill_items_treatment FOREIGN KEY (treatment_id)
        REFERENCES treatments (treatment_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL,
    CONSTRAINT chk_bill_items_quantity CHECK (quantity BETWEEN 1 AND 100),
    CONSTRAINT chk_bill_items_price CHECK (unit_price >= 0)
) ENGINE = InnoDB;

CREATE INDEX idx_bill_items_bill ON bill_items (bill_id);

CREATE TABLE IF NOT EXISTS audit_logs (
    audit_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NULL,
    action_type VARCHAR(40) NOT NULL,
    entity_type VARCHAR(60) NOT NULL,
    entity_id VARCHAR(80) NULL,
    action_summary VARCHAR(500) NOT NULL,
    source_ip VARCHAR(45) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (audit_id),
    CONSTRAINT fk_audit_logs_user FOREIGN KEY (user_id)
        REFERENCES users (user_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL
) ENGINE = InnoDB;

CREATE INDEX idx_audit_logs_entity
    ON audit_logs (entity_type, entity_id, created_at);
CREATE INDEX idx_audit_logs_user_date
    ON audit_logs (user_id, created_at);

DROP TRIGGER IF EXISTS trg_appointments_no_overlap_insert;
DROP TRIGGER IF EXISTS trg_appointments_no_overlap_update;
DROP TRIGGER IF EXISTS trg_bill_items_total_after_insert;
DROP TRIGGER IF EXISTS trg_bill_items_total_after_update;
DROP TRIGGER IF EXISTS trg_bill_items_total_after_delete;

DELIMITER $$

CREATE TRIGGER trg_appointments_no_overlap_insert
BEFORE INSERT ON appointments
FOR EACH ROW
BEGIN
    IF NEW.status NOT IN ('CANCELLED', 'NO_SHOW') AND EXISTS (
        SELECT 1
        FROM appointments existing
        WHERE existing.dentist_id = NEW.dentist_id
          AND existing.status NOT IN ('CANCELLED', 'NO_SHOW')
          AND NEW.scheduled_start < existing.scheduled_end
          AND NEW.scheduled_end > existing.scheduled_start
    ) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Dentist already has an overlapping appointment';
    END IF;
END$$

CREATE TRIGGER trg_appointments_no_overlap_update
BEFORE UPDATE ON appointments
FOR EACH ROW
BEGIN
    IF NEW.status NOT IN ('CANCELLED', 'NO_SHOW') AND EXISTS (
        SELECT 1
        FROM appointments existing
        WHERE existing.dentist_id = NEW.dentist_id
          AND existing.appointment_id <> NEW.appointment_id
          AND existing.status NOT IN ('CANCELLED', 'NO_SHOW')
          AND NEW.scheduled_start < existing.scheduled_end
          AND NEW.scheduled_end > existing.scheduled_start
    ) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Dentist already has an overlapping appointment';
    END IF;
END$$

CREATE TRIGGER trg_bill_items_total_after_insert
AFTER INSERT ON bill_items
FOR EACH ROW
BEGIN
    UPDATE bills
    SET treatment_subtotal = (
            SELECT COALESCE(SUM(line_total), 0.00)
            FROM bill_items
            WHERE bill_id = NEW.bill_id
        ),
        total_amount = GREATEST(
            0.00,
            consultation_fee + (
                SELECT COALESCE(SUM(line_total), 0.00)
                FROM bill_items
                WHERE bill_id = NEW.bill_id
            ) - discount_amount
        )
    WHERE bill_id = NEW.bill_id;
END$$

CREATE TRIGGER trg_bill_items_total_after_update
AFTER UPDATE ON bill_items
FOR EACH ROW
BEGIN
    UPDATE bills
    SET treatment_subtotal = (
            SELECT COALESCE(SUM(line_total), 0.00)
            FROM bill_items
            WHERE bill_id = NEW.bill_id
        ),
        total_amount = GREATEST(
            0.00,
            consultation_fee + (
                SELECT COALESCE(SUM(line_total), 0.00)
                FROM bill_items
                WHERE bill_id = NEW.bill_id
            ) - discount_amount
        )
    WHERE bill_id = NEW.bill_id;

    IF OLD.bill_id <> NEW.bill_id THEN
        UPDATE bills
        SET treatment_subtotal = (
                SELECT COALESCE(SUM(line_total), 0.00)
                FROM bill_items
                WHERE bill_id = OLD.bill_id
            ),
            total_amount = GREATEST(
                0.00,
                consultation_fee + (
                    SELECT COALESCE(SUM(line_total), 0.00)
                    FROM bill_items
                    WHERE bill_id = OLD.bill_id
                ) - discount_amount
            )
        WHERE bill_id = OLD.bill_id;
    END IF;
END$$

CREATE TRIGGER trg_bill_items_total_after_delete
AFTER DELETE ON bill_items
FOR EACH ROW
BEGIN
    UPDATE bills
    SET treatment_subtotal = (
            SELECT COALESCE(SUM(line_total), 0.00)
            FROM bill_items
            WHERE bill_id = OLD.bill_id
        ),
        total_amount = GREATEST(
            0.00,
            consultation_fee + (
                SELECT COALESCE(SUM(line_total), 0.00)
                FROM bill_items
                WHERE bill_id = OLD.bill_id
            ) - discount_amount
        )
    WHERE bill_id = OLD.bill_id;
END$$

DELIMITER ;

CREATE OR REPLACE VIEW vw_daily_appointments AS
SELECT
    a.appointment_id,
    a.appointment_number,
    DATE(a.scheduled_start) AS appointment_date,
    TIME(a.scheduled_start) AS start_time,
    TIME(a.scheduled_end) AS end_time,
    a.status,
    p.patient_number,
    CONCAT(p.first_name, ' ', p.last_name) AS patient_name,
    p.contact_number,
    d.dentist_code,
    d.full_name AS dentist_name,
    t.treatment_name
FROM appointments a
JOIN patients p ON p.patient_id = a.patient_id
JOIN dentists d ON d.dentist_id = a.dentist_id
LEFT JOIN treatments t ON t.treatment_id = a.primary_treatment_id;

CREATE OR REPLACE VIEW vw_revenue_summary AS
SELECT
    DATE(issued_at) AS revenue_date,
    COUNT(*) AS bill_count,
    SUM(total_amount) AS billed_total,
    SUM(amount_paid) AS received_total,
    SUM(total_amount - amount_paid) AS outstanding_total
FROM bills
WHERE payment_status <> 'VOID'
GROUP BY DATE(issued_at);

