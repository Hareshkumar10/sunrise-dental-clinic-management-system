
CREATE DATABASE /*!32312 IF NOT EXISTS*/ `sunrise_dental_clinic` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `sunrise_dental_clinic`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `account_closure_requests` (
  `closure_request_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `requested_by` bigint unsigned NOT NULL,
  `reason` varchar(500) DEFAULT NULL,
  `request_status` varchar(20) NOT NULL DEFAULT 'PENDING',
  `requested_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `reviewed_by` bigint unsigned DEFAULT NULL,
  `reviewed_at` datetime DEFAULT NULL,
  `scheduled_deletion_at` datetime DEFAULT NULL,
  PRIMARY KEY (`closure_request_id`),
  KEY `fk_closure_user` (`user_id`),
  KEY `fk_closure_requested_by` (`requested_by`),
  KEY `fk_closure_reviewed_by` (`reviewed_by`),
  KEY `idx_closure_status_date` (`request_status`,`requested_at`),
  CONSTRAINT `fk_closure_requested_by` FOREIGN KEY (`requested_by`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_closure_reviewed_by` FOREIGN KEY (`reviewed_by`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_closure_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_closure_status` CHECK ((`request_status` in (_utf8mb4'PENDING',_utf8mb4'APPROVED',_utf8mb4'REJECTED',_utf8mb4'CANCELLED',_utf8mb4'COMPLETED')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `account_requests` (
  `account_request_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `full_name` varchar(120) NOT NULL,
  `username` varchar(50) NOT NULL,
  `email` varchar(160) NOT NULL,
  `password_hash` varchar(100) NOT NULL,
  `requested_role_code` varchar(30) NOT NULL,
  `approved_role_id` bigint unsigned DEFAULT NULL,
  `request_status` varchar(20) NOT NULL DEFAULT 'PENDING',
  `rejection_reason` varchar(500) DEFAULT NULL,
  `requested_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `reviewed_by` bigint unsigned DEFAULT NULL,
  `reviewed_at` datetime DEFAULT NULL,
  PRIMARY KEY (`account_request_id`),
  UNIQUE KEY `uq_account_requests_username` (`username`),
  UNIQUE KEY `uq_account_requests_email` (`email`),
  KEY `fk_account_requests_role` (`approved_role_id`),
  KEY `fk_account_requests_reviewer` (`reviewed_by`),
  KEY `idx_account_requests_status_date` (`request_status`,`requested_at`),
  CONSTRAINT `fk_account_requests_reviewer` FOREIGN KEY (`reviewed_by`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_account_requests_role` FOREIGN KEY (`approved_role_id`) REFERENCES `roles` (`role_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `chk_account_requests_status` CHECK ((`request_status` in (_utf8mb4'PENDING',_utf8mb4'APPROVED',_utf8mb4'REJECTED')))
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `appointments` (
  `appointment_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `appointment_number` varchar(24) NOT NULL,
  `patient_id` bigint unsigned NOT NULL,
  `dentist_id` bigint unsigned NOT NULL,
  `primary_treatment_id` bigint unsigned DEFAULT NULL,
  `scheduled_start` datetime NOT NULL,
  `scheduled_end` datetime NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'SCHEDULED',
  `reason` varchar(500) DEFAULT NULL,
  `clinical_notes` text,
  `cancellation_reason` varchar(255) DEFAULT NULL,
  `created_by` bigint unsigned NOT NULL,
  `updated_by` bigint unsigned DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`appointment_id`),
  UNIQUE KEY `uq_appointments_number` (`appointment_number`),
  KEY `fk_appointments_treatment` (`primary_treatment_id`),
  KEY `fk_appointments_created_by` (`created_by`),
  KEY `fk_appointments_updated_by` (`updated_by`),
  KEY `idx_appointments_patient_date` (`patient_id`,`scheduled_start`),
  KEY `idx_appointments_dentist_schedule` (`dentist_id`,`scheduled_start`,`scheduled_end`),
  KEY `idx_appointments_status_date` (`status`,`scheduled_start`),
  CONSTRAINT `fk_appointments_created_by` FOREIGN KEY (`created_by`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_appointments_dentist` FOREIGN KEY (`dentist_id`) REFERENCES `dentists` (`dentist_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_appointments_patient` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_appointments_treatment` FOREIGN KEY (`primary_treatment_id`) REFERENCES `treatments` (`treatment_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_appointments_updated_by` FOREIGN KEY (`updated_by`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `chk_appointments_status` CHECK ((`status` in (_utf8mb4'SCHEDULED',_utf8mb4'CONFIRMED',_utf8mb4'CHECKED_IN',_utf8mb4'IN_PROGRESS',_utf8mb4'COMPLETED',_utf8mb4'CANCELLED',_utf8mb4'NO_SHOW'))),
  CONSTRAINT `chk_appointments_times` CHECK ((`scheduled_end` > `scheduled_start`))
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audit_logs` (
  `audit_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned DEFAULT NULL,
  `action_type` varchar(40) NOT NULL,
  `entity_type` varchar(60) NOT NULL,
  `entity_id` varchar(80) DEFAULT NULL,
  `action_summary` varchar(500) NOT NULL,
  `source_ip` varchar(45) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`audit_id`),
  KEY `idx_audit_logs_entity` (`entity_type`,`entity_id`,`created_at`),
  KEY `idx_audit_logs_user_date` (`user_id`,`created_at`),
  CONSTRAINT `fk_audit_logs_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bill_items` (
  `bill_item_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `bill_id` bigint unsigned NOT NULL,
  `treatment_id` bigint unsigned DEFAULT NULL,
  `description` varchar(180) NOT NULL,
  `quantity` smallint unsigned NOT NULL DEFAULT '1',
  `unit_price` decimal(10,2) NOT NULL,
  `line_total` decimal(10,2) GENERATED ALWAYS AS ((`quantity` * `unit_price`)) STORED,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`bill_item_id`),
  KEY `fk_bill_items_treatment` (`treatment_id`),
  KEY `idx_bill_items_bill` (`bill_id`),
  CONSTRAINT `fk_bill_items_bill` FOREIGN KEY (`bill_id`) REFERENCES `bills` (`bill_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_bill_items_treatment` FOREIGN KEY (`treatment_id`) REFERENCES `treatments` (`treatment_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `chk_bill_items_price` CHECK ((`unit_price` >= 0)),
  CONSTRAINT `chk_bill_items_quantity` CHECK ((`quantity` between 1 and 100))
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bills` (
  `bill_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `bill_number` varchar(24) NOT NULL,
  `appointment_id` bigint unsigned NOT NULL,
  `consultation_fee` decimal(10,2) NOT NULL DEFAULT '0.00',
  `treatment_subtotal` decimal(10,2) NOT NULL DEFAULT '0.00',
  `discount_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `total_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `amount_paid` decimal(10,2) NOT NULL DEFAULT '0.00',
  `payment_status` varchar(20) NOT NULL DEFAULT 'UNPAID',
  `payment_method` varchar(20) DEFAULT NULL,
  `issued_by` bigint unsigned NOT NULL,
  `issued_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`bill_id`),
  UNIQUE KEY `uq_bills_number` (`bill_number`),
  UNIQUE KEY `uq_bills_appointment` (`appointment_id`),
  KEY `fk_bills_issued_by` (`issued_by`),
  KEY `idx_bills_issued_at` (`issued_at`),
  KEY `idx_bills_payment_status` (`payment_status`),
  CONSTRAINT `fk_bills_appointment` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_bills_issued_by` FOREIGN KEY (`issued_by`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_bills_discount` CHECK ((`discount_amount` <= (`consultation_fee` + `treatment_subtotal`))),
  CONSTRAINT `chk_bills_method` CHECK (((`payment_method` is null) or (`payment_method` in (_utf8mb4'CASH',_utf8mb4'CARD',_utf8mb4'BANK_TRANSFER',_utf8mb4'OTHER')))),
  CONSTRAINT `chk_bills_paid` CHECK ((`amount_paid` <= `total_amount`)),
  CONSTRAINT `chk_bills_status` CHECK ((`payment_status` in (_utf8mb4'UNPAID',_utf8mb4'PARTIALLY_PAID',_utf8mb4'PAID',_utf8mb4'VOID'))),
  CONSTRAINT `chk_bills_values` CHECK (((`consultation_fee` >= 0) and (`treatment_subtotal` >= 0) and (`discount_amount` >= 0) and (`total_amount` >= 0) and (`amount_paid` >= 0)))
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clinical_record_amendments` (
  `amendment_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `clinical_record_id` bigint unsigned NOT NULL,
  `amendment_text` text NOT NULL,
  `amendment_reason` varchar(500) NOT NULL,
  `amended_by` bigint unsigned NOT NULL,
  `amended_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`amendment_id`),
  KEY `fk_amendments_record` (`clinical_record_id`),
  KEY `fk_amendments_user` (`amended_by`),
  CONSTRAINT `fk_amendments_record` FOREIGN KEY (`clinical_record_id`) REFERENCES `clinical_records` (`clinical_record_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_amendments_user` FOREIGN KEY (`amended_by`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clinical_records` (
  `clinical_record_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `appointment_id` bigint unsigned NOT NULL,
  `patient_id` bigint unsigned NOT NULL,
  `dentist_id` bigint unsigned NOT NULL,
  `findings` text NOT NULL,
  `treatment_notes` text NOT NULL,
  `prescription` text,
  `follow_up_date` date DEFAULT NULL,
  `follow_up_advice` varchar(500) DEFAULT NULL,
  `record_status` varchar(20) NOT NULL DEFAULT 'DRAFT',
  `created_by` bigint unsigned NOT NULL,
  `completed_at` datetime DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`clinical_record_id`),
  UNIQUE KEY `uq_clinical_records_appointment` (`appointment_id`),
  KEY `fk_clinical_records_dentist` (`dentist_id`),
  KEY `fk_clinical_records_creator` (`created_by`),
  KEY `idx_clinical_records_patient_date` (`patient_id`,`created_at`),
  CONSTRAINT `fk_clinical_records_appointment` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_clinical_records_creator` FOREIGN KEY (`created_by`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_clinical_records_dentist` FOREIGN KEY (`dentist_id`) REFERENCES `dentists` (`dentist_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_clinical_records_patient` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_clinical_records_status` CHECK ((`record_status` in (_utf8mb4'DRAFT',_utf8mb4'COMPLETED',_utf8mb4'AMENDED')))
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dentists` (
  `dentist_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned DEFAULT NULL,
  `dentist_code` varchar(20) NOT NULL,
  `full_name` varchar(120) NOT NULL,
  `specialization` varchar(100) DEFAULT NULL,
  `registration_number` varchar(50) NOT NULL,
  `contact_number` varchar(20) DEFAULT NULL,
  `email` varchar(160) DEFAULT NULL,
  `consultation_fee` decimal(10,2) NOT NULL DEFAULT '0.00',
  `active` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`dentist_id`),
  UNIQUE KEY `uq_dentists_code` (`dentist_code`),
  UNIQUE KEY `uq_dentists_registration` (`registration_number`),
  UNIQUE KEY `uq_dentists_email` (`email`),
  UNIQUE KEY `uq_dentists_user` (`user_id`),
  CONSTRAINT `fk_dentists_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `chk_dentists_fee` CHECK ((`consultation_fee` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login_attempts` (
  `login_attempt_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned DEFAULT NULL,
  `login_identifier` varchar(160) NOT NULL,
  `successful` tinyint(1) NOT NULL,
  `failure_reason` varchar(80) DEFAULT NULL,
  `source_ip` varchar(45) DEFAULT NULL,
  `user_agent` varchar(500) DEFAULT NULL,
  `attempted_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`login_attempt_id`),
  KEY `fk_login_attempts_user` (`user_id`),
  KEY `idx_login_attempts_identifier_date` (`login_identifier`,`attempted_at`),
  KEY `idx_login_attempts_ip_date` (`source_ip`,`attempted_at`),
  CONSTRAINT `fk_login_attempts_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notification_events` (
  `notification_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned DEFAULT NULL,
  `channel` varchar(12) NOT NULL,
  `template_code` varchar(60) NOT NULL,
  `destination_masked` varchar(160) NOT NULL,
  `delivery_status` varchar(20) NOT NULL DEFAULT 'QUEUED',
  `provider_reference` varchar(120) DEFAULT NULL,
  `failure_summary` varchar(255) DEFAULT NULL,
  `queued_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `sent_at` datetime DEFAULT NULL,
  PRIMARY KEY (`notification_id`),
  KEY `idx_notifications_user_date` (`user_id`,`queued_at`),
  CONSTRAINT `fk_notification_events_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `chk_notification_channel` CHECK ((`channel` in (_utf8mb4'EMAIL',_utf8mb4'SMS'))),
  CONSTRAINT `chk_notification_status` CHECK ((`delivery_status` in (_utf8mb4'QUEUED',_utf8mb4'SENT',_utf8mb4'DELIVERED',_utf8mb4'FAILED')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `patients` (
  `patient_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `patient_number` varchar(20) NOT NULL,
  `first_name` varchar(60) NOT NULL,
  `last_name` varchar(60) NOT NULL,
  `date_of_birth` date DEFAULT NULL,
  `gender` varchar(20) DEFAULT NULL,
  `address_line1` varchar(160) NOT NULL,
  `address_line2` varchar(160) DEFAULT NULL,
  `city` varchar(80) NOT NULL DEFAULT 'Colombo',
  `contact_number` varchar(20) NOT NULL,
  `email` varchar(160) DEFAULT NULL,
  `emergency_contact_name` varchar(120) DEFAULT NULL,
  `emergency_contact_number` varchar(20) DEFAULT NULL,
  `medical_notes` text,
  `active` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`patient_id`),
  UNIQUE KEY `uq_patients_number` (`patient_number`),
  KEY `idx_patients_name` (`last_name`,`first_name`),
  KEY `idx_patients_contact` (`contact_number`),
  CONSTRAINT `chk_patients_contact` CHECK ((char_length(`contact_number`) between 7 and 20)),
  CONSTRAINT `chk_patients_gender` CHECK (((`gender` is null) or (`gender` in (_utf8mb4'MALE',_utf8mb4'FEMALE',_utf8mb4'OTHER',_utf8mb4'PREFER_NOT_TO_SAY'))))
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payments` (
  `payment_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `receipt_number` varchar(24) NOT NULL,
  `bill_id` bigint unsigned NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `payment_method` varchar(20) NOT NULL,
  `reference_number` varchar(80) DEFAULT NULL,
  `payment_status` varchar(20) NOT NULL DEFAULT 'COMPLETED',
  `paid_by` bigint unsigned NOT NULL,
  `paid_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `reversal_reason` varchar(500) DEFAULT NULL,
  `reversed_by` bigint unsigned DEFAULT NULL,
  `reversed_at` datetime DEFAULT NULL,
  PRIMARY KEY (`payment_id`),
  UNIQUE KEY `uq_payments_receipt` (`receipt_number`),
  KEY `fk_payments_paid_by` (`paid_by`),
  KEY `fk_payments_reversed_by` (`reversed_by`),
  KEY `idx_payments_bill_date` (`bill_id`,`paid_at`),
  CONSTRAINT `fk_payments_bill` FOREIGN KEY (`bill_id`) REFERENCES `bills` (`bill_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_payments_paid_by` FOREIGN KEY (`paid_by`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_payments_reversed_by` FOREIGN KEY (`reversed_by`) REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `chk_payments_amount` CHECK ((`amount` > 0)),
  CONSTRAINT `chk_payments_method` CHECK ((`payment_method` in (_utf8mb4'CASH',_utf8mb4'CARD',_utf8mb4'BANK_TRANSFER',_utf8mb4'OTHER'))),
  CONSTRAINT `chk_payments_status` CHECK ((`payment_status` in (_utf8mb4'COMPLETED',_utf8mb4'REVERSED')))
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `permissions` (
  `permission_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `permission_code` varchar(80) NOT NULL,
  `permission_name` varchar(120) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`permission_id`),
  UNIQUE KEY `uq_permissions_code` (`permission_code`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `privacy_consents` (
  `consent_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `consent_type` varchar(60) NOT NULL,
  `policy_version` varchar(30) NOT NULL,
  `granted` tinyint(1) NOT NULL,
  `recorded_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `source_ip` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`consent_id`),
  KEY `idx_privacy_consents_user_type` (`user_id`,`consent_type`,`recorded_at`),
  CONSTRAINT `fk_privacy_consents_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role_permissions` (
  `role_id` bigint unsigned NOT NULL,
  `permission_id` bigint unsigned NOT NULL,
  `granted_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`role_id`,`permission_id`),
  KEY `fk_role_permissions_permission` (`permission_id`),
  CONSTRAINT `fk_role_permissions_permission` FOREIGN KEY (`permission_id`) REFERENCES `permissions` (`permission_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_role_permissions_role` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `role_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `role_code` varchar(30) NOT NULL,
  `role_name` varchar(60) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`role_id`),
  UNIQUE KEY `uq_roles_code` (`role_code`),
  UNIQUE KEY `uq_roles_name` (`role_name`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `staff_profiles` (
  `staff_profile_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `staff_number` varchar(20) NOT NULL,
  `first_name` varchar(60) NOT NULL,
  `last_name` varchar(60) NOT NULL,
  `nic_number` varchar(20) DEFAULT NULL,
  `date_of_birth` date DEFAULT NULL,
  `gender` varchar(20) DEFAULT NULL,
  `address_line1` varchar(160) DEFAULT NULL,
  `address_line2` varchar(160) DEFAULT NULL,
  `city` varchar(80) NOT NULL DEFAULT 'Colombo',
  `emergency_contact_name` varchar(120) DEFAULT NULL,
  `emergency_contact_number` varchar(20) DEFAULT NULL,
  `job_title` varchar(80) DEFAULT NULL,
  `joined_date` date DEFAULT NULL,
  `profile_photo_path` varchar(255) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`staff_profile_id`),
  UNIQUE KEY `uq_staff_profiles_user` (`user_id`),
  UNIQUE KEY `uq_staff_profiles_number` (`staff_number`),
  UNIQUE KEY `uq_staff_profiles_nic` (`nic_number`),
  KEY `idx_staff_profiles_name` (`last_name`,`first_name`),
  KEY `idx_staff_profiles_city` (`city`),
  CONSTRAINT `fk_staff_profiles_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_staff_profiles_emergency_phone` CHECK (((`emergency_contact_number` is null) or (char_length(`emergency_contact_number`) between 7 and 20))),
  CONSTRAINT `chk_staff_profiles_gender` CHECK (((`gender` is null) or (`gender` in (_utf8mb4'MALE',_utf8mb4'FEMALE',_utf8mb4'OTHER',_utf8mb4'PREFER_NOT_TO_SAY'))))
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `treatments` (
  `treatment_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `treatment_code` varchar(20) NOT NULL,
  `treatment_name` varchar(120) NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `standard_fee` decimal(10,2) NOT NULL,
  `estimated_minutes` smallint unsigned NOT NULL DEFAULT '30',
  `active` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`treatment_id`),
  UNIQUE KEY `uq_treatments_code` (`treatment_code`),
  UNIQUE KEY `uq_treatments_name` (`treatment_name`),
  CONSTRAINT `chk_treatments_duration` CHECK ((`estimated_minutes` between 5 and 480)),
  CONSTRAINT `chk_treatments_fee` CHECK ((`standard_fee` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_sessions` (
  `session_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `refresh_token_hash` varbinary(64) NOT NULL,
  `source_ip` varchar(45) DEFAULT NULL,
  `user_agent` varchar(500) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `last_used_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `expires_at` datetime NOT NULL,
  `revoked_at` datetime DEFAULT NULL,
  `revoke_reason` varchar(160) DEFAULT NULL,
  PRIMARY KEY (`session_id`),
  UNIQUE KEY `uq_sessions_refresh_hash` (`refresh_token_hash`),
  KEY `idx_sessions_user_active` (`user_id`,`revoked_at`,`expires_at`),
  CONSTRAINT `fk_sessions_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `user_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `role_id` bigint unsigned NOT NULL,
  `username` varchar(50) NOT NULL,
  `password_hash` varchar(100) NOT NULL,
  `full_name` varchar(120) NOT NULL,
  `email` varchar(160) DEFAULT NULL,
  `phone_number` varchar(20) DEFAULT NULL,
  `email_verified` tinyint(1) NOT NULL DEFAULT '0',
  `phone_verified` tinyint(1) NOT NULL DEFAULT '0',
  `account_status` varchar(24) NOT NULL DEFAULT 'PENDING_VERIFICATION',
  `active` tinyint(1) NOT NULL DEFAULT '1',
  `failed_login_attempts` smallint unsigned NOT NULL DEFAULT '0',
  `locked_until` datetime DEFAULT NULL,
  `last_login_at` datetime DEFAULT NULL,
  `password_changed_at` datetime DEFAULT NULL,
  `deactivated_at` datetime DEFAULT NULL,
  `deletion_requested_at` datetime DEFAULT NULL,
  `version` bigint unsigned NOT NULL DEFAULT '0',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uq_users_username` (`username`),
  UNIQUE KEY `uq_users_email` (`email`),
  UNIQUE KEY `uq_users_phone` (`phone_number`),
  KEY `fk_users_role` (`role_id`),
  CONSTRAINT `fk_users_role` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_users_account_status` CHECK ((`account_status` in (_utf8mb4'PENDING_VERIFICATION',_utf8mb4'ACTIVE',_utf8mb4'LOCKED',_utf8mb4'SUSPENDED',_utf8mb4'DEACTIVATED',_utf8mb4'DELETION_PENDING',_utf8mb4'DELETED'))),
  CONSTRAINT `chk_users_failed_logins` CHECK ((`failed_login_attempts` <= 20))
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `verification_tokens` (
  `verification_id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `purpose` varchar(30) NOT NULL,
  `channel` varchar(12) NOT NULL,
  `destination` varchar(160) NOT NULL,
  `token_hash` varbinary(64) NOT NULL,
  `failed_attempts` smallint unsigned NOT NULL DEFAULT '0',
  `expires_at` datetime NOT NULL,
  `consumed_at` datetime DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`verification_id`),
  UNIQUE KEY `uq_verification_token_hash` (`token_hash`),
  KEY `idx_verification_user_purpose` (`user_id`,`purpose`,`expires_at`),
  CONSTRAINT `fk_verification_tokens_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_verification_attempts` CHECK ((`failed_attempts` <= 10)),
  CONSTRAINT `chk_verification_channel` CHECK ((`channel` in (_utf8mb4'EMAIL',_utf8mb4'SMS'))),
  CONSTRAINT `chk_verification_purpose` CHECK ((`purpose` in (_utf8mb4'SIGNUP',_utf8mb4'EMAIL_CHANGE',_utf8mb4'PHONE_CHANGE',_utf8mb4'PASSWORD_RESET')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
