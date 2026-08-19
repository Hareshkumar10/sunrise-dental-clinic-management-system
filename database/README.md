# Database

The MySQL database stores staff access, patients, dentists, treatments, appointments, bills, and audit history for the Sunrise Dental Clinic Management System.

## Database details

- Schema: `sunrise_dental_clinic`
- Engine: MySQL 8.0+
- Character set: `utf8mb4`
- Time zone: application-configured local clinic time

## Migration order

Run the scripts in filename order:

1. `migrations/V1__initial_schema.sql`
2. `migrations/V2__reference_data.sql`
3. `migrations/V3__user_security_and_rbac.sql`
4. `migrations/V4__staff_profiles_and_operational_access.sql`
5. `verification/verify_schema.sql`

The first migration creates the normalized operational schema. The second inserts safe reference data only. The third adds verified contact details, permission mappings, secure session and verification-token storage, login-attempt tracking, notification history, privacy consent and safeguarded account-closure requests. The fourth adds staff employment profiles, optional dentist login links and role-based operational permissions. No migration creates a default password or stores credentials.

## Security

Application database credentials must be supplied through local environment variables or an ignored local configuration file. User passwords are stored as BCrypt hashes by the application and never as plain text.

## Reset policy

The migrations do not drop the schema or existing tables. Any destructive reset must be performed manually only after an explicit backup and approval.
