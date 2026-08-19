package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.time.LocalDate;

public final class Patient {
    private final Long id;
    private final String patientNumber;
    private final String firstName;
    private final String lastName;
    private final LocalDate dateOfBirth;
    private final Gender gender;
    private final String addressLine1;
    private final String addressLine2;
    private final String city;
    private final String contactNumber;
    private final String email;
    private final String emergencyContactName;
    private final String emergencyContactNumber;
    private final String medicalNotes;
    private final boolean active;

    public Patient(Long id, String patientNumber, String firstName, String lastName,
                   LocalDate dateOfBirth, Gender gender, String addressLine1, String addressLine2,
                   String city, String contactNumber, String email, String emergencyContactName,
                   String emergencyContactNumber, String medicalNotes, boolean active) {
        if (dateOfBirth != null && dateOfBirth.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future");
        }
        this.id = id;
        this.patientNumber = DomainValidation.required(patientNumber, "Patient number", 20);
        this.firstName = DomainValidation.required(firstName, "First name", 60);
        this.lastName = DomainValidation.required(lastName, "Last name", 60);
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.addressLine1 = DomainValidation.required(addressLine1, "Address", 160);
        this.addressLine2 = DomainValidation.optional(addressLine2, "Address line 2", 160);
        this.city = DomainValidation.required(city, "City", 80);
        this.contactNumber = DomainValidation.phone(contactNumber, "Contact number", true);
        this.email = DomainValidation.email(email);
        this.emergencyContactName = DomainValidation.optional(emergencyContactName, "Emergency contact name", 120);
        this.emergencyContactNumber = DomainValidation.phone(emergencyContactNumber, "Emergency contact number", false);
        this.medicalNotes = DomainValidation.optional(medicalNotes, "Medical notes", 5000);
        this.active = active;
    }

    public Long getId() { return id; }
    public String getPatientNumber() { return patientNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public Gender getGender() { return gender; }
    public String getAddressLine1() { return addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public String getCity() { return city; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }
    public String getEmergencyContactName() { return emergencyContactName; }
    public String getEmergencyContactNumber() { return emergencyContactNumber; }
    public String getMedicalNotes() { return medicalNotes; }
    public boolean isActive() { return active; }
}
