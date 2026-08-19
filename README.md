# Sunrise Dental Clinic Management System

A modern Java application for managing patients, dental appointments, treatments, billing, staff access, and operational reports.

## Project ownership

Designed and developed by **Hareshkumar**.

## Architecture

- `desktop-client` - Java Swing `JFrame` desktop client with FlatLaf, MigLayout and JFreeChart
- `backend-api` - Spring Boot REST API and business services
- `shared-domain` - Shared domain models and validation contracts
- `database` - MySQL schema, migrations, and development data

The application follows a layered, distributed architecture with a Swing client communicating with REST services backed by MySQL. One `MainApplicationFrame` uses controlled `CardLayout` navigation. Administrators and receptionists require authenticated accounts, dentists may have an optional linked account, and patients remain clinical records without login credentials.

## Development tools

- Apache NetBeans IDE 25
- Java 21 language level
- Apache Maven
- MySQL Server and MySQL Workbench
- Git and GitHub

## Status

The Swing navigation foundation, shared domain model, MySQL security schema, database-backed staff authentication and patient management are implemented. Patient records support secured registration, search, editing and non-destructive deactivation. Login uses bcrypt verification, temporary lockout, recorded attempts and hashed bearer sessions. Remaining feature services are developed incrementally with automated tests.
