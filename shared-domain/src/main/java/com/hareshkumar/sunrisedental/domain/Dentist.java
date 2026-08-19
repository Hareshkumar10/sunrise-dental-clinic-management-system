package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.math.BigDecimal;

public final class Dentist {
    private final Long id;
    private final Long userId;
    private final String dentistCode;
    private final String fullName;
    private final String specialization;
    private final String registrationNumber;
    private final String contactNumber;
    private final String email;
    private final BigDecimal consultationFee;
    private final boolean active;

    public Dentist(Long id, String dentistCode, String fullName, String specialization,
                   String registrationNumber, String contactNumber, String email,
                   BigDecimal consultationFee, boolean active) {
        this(id, null, dentistCode, fullName, specialization, registrationNumber,
                contactNumber, email, consultationFee, active);
    }

    public Dentist(Long id, Long userId, String dentistCode, String fullName, String specialization,
                   String registrationNumber, String contactNumber, String email,
                   BigDecimal consultationFee, boolean active) {
        this.id = id;
        this.userId = userId;
        this.dentistCode = DomainValidation.required(dentistCode, "Dentist code", 20);
        this.fullName = DomainValidation.required(fullName, "Dentist name", 120);
        this.specialization = DomainValidation.optional(specialization, "Specialization", 100);
        this.registrationNumber = DomainValidation.required(registrationNumber, "Registration number", 50);
        this.contactNumber = DomainValidation.phone(contactNumber, "Contact number", false);
        this.email = DomainValidation.email(email);
        this.consultationFee = DomainValidation.money(consultationFee, "Consultation fee");
        this.active = active;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public boolean hasLoginAccount() { return userId != null; }
    public String getDentistCode() { return dentistCode; }
    public String getFullName() { return fullName; }
    public String getSpecialization() { return specialization; }
    public String getRegistrationNumber() { return registrationNumber; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public boolean isActive() { return active; }
}
