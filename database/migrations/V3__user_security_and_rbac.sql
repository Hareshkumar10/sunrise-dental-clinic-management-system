-- Sunrise Dental Clinic Management System
-- User verification, RBAC, sessions, privacy and security audit support
-- Author: Hareshkumar

USE sunrise_dental_clinic;

ALTER TABLE users
    ADD COLUMN phone_number VARCHAR(20) NULL AFTER email,
    ADD COLUMN email_verified BOOLEAN NOT NULL DEFAULT FALSE AFTER phone_number,
    ADD COLUMN phone_verified BOOLEAN NOT NULL DEFAULT FALSE AFTER email_verified,
    ADD COLUMN account_status VARCHAR(24) NOT NULL DEFAULT 'PENDING_VERIFICATION' AFTER phone_verified,
    ADD COLUMN password_changed_at DATETIME NULL AFTER last_login_at,
    ADD COLUMN deactivated_at DATETIME NULL AFTER password_changed_at,
    ADD COLUMN deletion_requested_at DATETIME NULL AFTER deactivated_at,
    ADD COLUMN version BIGINT UNSIGNED NOT NULL DEFAULT 0 AFTER deletion_requested_at,
    ADD CONSTRAINT uq_users_phone UNIQUE (phone_number),
    ADD CONSTRAINT chk_users_account_status CHECK (
        account_status IN ('PENDING_VERIFICATION', 'ACTIVE', 'LOCKED', 'SUSPENDED',
                           'DEACTIVATED', 'DELETION_PENDING', 'DELETED')
    );

UPDATE users
SET account_status = CASE WHEN active = TRUE THEN 'ACTIVE' ELSE 'DEACTIVATED' END
WHERE user_id > 0
  AND account_status = 'PENDING_VERIFICATION';

CREATE TABLE permissions (
    permission_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    permission_code VARCHAR(80) NOT NULL,
    permission_name VARCHAR(120) NOT NULL,
    description VARCHAR(255) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (permission_id),
    CONSTRAINT uq_permissions_code UNIQUE (permission_code)
) ENGINE = InnoDB;

CREATE TABLE role_permissions (
    role_id BIGINT UNSIGNED NOT NULL,
    permission_id BIGINT UNSIGNED NOT NULL,
    granted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_role_permissions_role FOREIGN KEY (role_id)
        REFERENCES roles (role_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_role_permissions_permission FOREIGN KEY (permission_id)
        REFERENCES permissions (permission_id) ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE TABLE verification_tokens (
    verification_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NOT NULL,
    purpose VARCHAR(30) NOT NULL,
    channel VARCHAR(12) NOT NULL,
    destination VARCHAR(160) NOT NULL,
    token_hash VARBINARY(64) NOT NULL,
    failed_attempts SMALLINT UNSIGNED NOT NULL DEFAULT 0,
    expires_at DATETIME NOT NULL,
    consumed_at DATETIME NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (verification_id),
    CONSTRAINT uq_verification_token_hash UNIQUE (token_hash),
    CONSTRAINT fk_verification_tokens_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_verification_purpose CHECK (
        purpose IN ('SIGNUP', 'EMAIL_CHANGE', 'PHONE_CHANGE', 'PASSWORD_RESET')
    ),
    CONSTRAINT chk_verification_channel CHECK (channel IN ('EMAIL', 'SMS')),
    CONSTRAINT chk_verification_attempts CHECK (failed_attempts <= 10)
) ENGINE = InnoDB;

CREATE INDEX idx_verification_user_purpose
    ON verification_tokens (user_id, purpose, expires_at);

CREATE TABLE user_sessions (
    session_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NOT NULL,
    refresh_token_hash VARBINARY(64) NOT NULL,
    source_ip VARCHAR(45) NULL,
    user_agent VARCHAR(500) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_used_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at DATETIME NOT NULL,
    revoked_at DATETIME NULL,
    revoke_reason VARCHAR(160) NULL,
    PRIMARY KEY (session_id),
    CONSTRAINT uq_sessions_refresh_hash UNIQUE (refresh_token_hash),
    CONSTRAINT fk_sessions_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE INDEX idx_sessions_user_active
    ON user_sessions (user_id, revoked_at, expires_at);

CREATE TABLE login_attempts (
    login_attempt_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NULL,
    login_identifier VARCHAR(160) NOT NULL,
    successful BOOLEAN NOT NULL,
    failure_reason VARCHAR(80) NULL,
    source_ip VARCHAR(45) NULL,
    user_agent VARCHAR(500) NULL,
    attempted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (login_attempt_id),
    CONSTRAINT fk_login_attempts_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE = InnoDB;

CREATE INDEX idx_login_attempts_identifier_date
    ON login_attempts (login_identifier, attempted_at);
CREATE INDEX idx_login_attempts_ip_date
    ON login_attempts (source_ip, attempted_at);

CREATE TABLE notification_events (
    notification_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NULL,
    channel VARCHAR(12) NOT NULL,
    template_code VARCHAR(60) NOT NULL,
    destination_masked VARCHAR(160) NOT NULL,
    delivery_status VARCHAR(20) NOT NULL DEFAULT 'QUEUED',
    provider_reference VARCHAR(120) NULL,
    failure_summary VARCHAR(255) NULL,
    queued_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    sent_at DATETIME NULL,
    PRIMARY KEY (notification_id),
    CONSTRAINT fk_notification_events_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT chk_notification_channel CHECK (channel IN ('EMAIL', 'SMS')),
    CONSTRAINT chk_notification_status CHECK (
        delivery_status IN ('QUEUED', 'SENT', 'DELIVERED', 'FAILED')
    )
) ENGINE = InnoDB;

CREATE INDEX idx_notifications_user_date
    ON notification_events (user_id, queued_at);

CREATE TABLE privacy_consents (
    consent_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NOT NULL,
    consent_type VARCHAR(60) NOT NULL,
    policy_version VARCHAR(30) NOT NULL,
    granted BOOLEAN NOT NULL,
    recorded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    source_ip VARCHAR(45) NULL,
    PRIMARY KEY (consent_id),
    CONSTRAINT fk_privacy_consents_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE INDEX idx_privacy_consents_user_type
    ON privacy_consents (user_id, consent_type, recorded_at);

CREATE TABLE account_closure_requests (
    closure_request_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    user_id BIGINT UNSIGNED NOT NULL,
    requested_by BIGINT UNSIGNED NOT NULL,
    reason VARCHAR(500) NULL,
    request_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    requested_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    reviewed_by BIGINT UNSIGNED NULL,
    reviewed_at DATETIME NULL,
    scheduled_deletion_at DATETIME NULL,
    PRIMARY KEY (closure_request_id),
    CONSTRAINT fk_closure_user FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_closure_requested_by FOREIGN KEY (requested_by)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_closure_reviewed_by FOREIGN KEY (reviewed_by)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT chk_closure_status CHECK (
        request_status IN ('PENDING', 'APPROVED', 'REJECTED', 'CANCELLED', 'COMPLETED')
    )
) ENGINE = InnoDB;

CREATE INDEX idx_closure_status_date
    ON account_closure_requests (request_status, requested_at);

INSERT INTO permissions (permission_code, permission_name, description)
VALUES
    ('PROFILE_SELF_READ', 'View own profile', 'Read the signed-in user profile'),
    ('PROFILE_SELF_UPDATE', 'Update own profile', 'Update permitted fields on the signed-in user profile'),
    ('USER_READ_ALL', 'View all users', 'Search and view all user accounts'),
    ('USER_CREATE', 'Create users', 'Create staff user accounts'),
    ('USER_UPDATE_ALL', 'Update all users', 'Edit any user account'),
    ('USER_STATUS_MANAGE', 'Manage account status', 'Activate, lock, suspend or deactivate accounts'),
    ('USER_ROLE_ASSIGN', 'Assign roles', 'Assign an operational role to a user'),
    ('USER_BULK_MANAGE', 'Bulk user operations', 'Apply approved operations to multiple users'),
    ('AUDIT_READ', 'Review audit logs', 'Search and review system audit records')
AS new
ON DUPLICATE KEY UPDATE
    permission_name = new.permission_name,
    description = new.description;

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r
JOIN permissions p ON p.permission_code IN ('PROFILE_SELF_READ', 'PROFILE_SELF_UPDATE')
WHERE r.role_code IN ('RECEPTIONIST', 'DENTIST')
ON DUPLICATE KEY UPDATE granted_at = role_permissions.granted_at;

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r
CROSS JOIN permissions p
WHERE r.role_code = 'ADMIN'
ON DUPLICATE KEY UPDATE granted_at = role_permissions.granted_at;
