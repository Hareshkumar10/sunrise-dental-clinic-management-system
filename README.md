# Sunrise Dental Clinic Management System

This is a Java Swing desktop application developed for the CIS6003 assessment. It manages patients, appointments, clinical records, treatments, billing, staff accounts and reports for a dental clinic.

## Development tools

- Apache NetBeans IDE 25
- Java 21
- Apache Ant
- MySQL Server and MySQL Workbench
- Git and GitHub

## Project structure

- `src` - Java source code and NetBeans Swing forms
- `test` - JUnit automated tests
- `database` - MySQL schema, sample data and database checks
- `lib` - libraries required by the application
- `config` - local database configuration

The Java code uses a simple layered structure:

`Swing interface -> Service classes -> DAO classes -> MySQL database`

## Main functions

- Staff login and role-based access
- Administrator approval of requested accounts
- Patient registration, editing, searching and archiving
- Appointment booking, rescheduling and dentist availability checking
- Clinical records and treatment notes
- Dentist and treatment management
- Invoice creation, payment recording and receipt generation
- Reports, audit history, clinic setup and staff profiles
- Appointment lookup through a small HTTP/JSON service

## Build and test

Open the project in NetBeans and use **Clean and Build Project**, or run:

```text
ant clean test jar
```

The generated application file is placed in the `dist` folder. MySQL must be running and the local `config/application.properties` file must contain the correct connection settings.

## Source control

The GitHub Actions workflow creates the MySQL test database, runs the automated tests and builds the application with Apache Ant.
