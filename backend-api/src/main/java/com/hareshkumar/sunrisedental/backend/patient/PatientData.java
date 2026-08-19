package com.hareshkumar.sunrisedental.backend.patient;

import com.hareshkumar.sunrisedental.domain.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PatientData(Long id, String patientNumber,
        @NotBlank @Size(max=60) String firstName,
        @NotBlank @Size(max=60) String lastName,
        String dateOfBirth, Gender gender,
        @NotBlank @Size(max=160) String addressLine1,
        @Size(max=160) String addressLine2,
        @NotBlank @Size(max=80) String city,
        @NotBlank @Size(max=20) String contactNumber,
        @Size(max=160) String email,
        @Size(max=120) String emergencyContactName,
        @Size(max=20) String emergencyContactNumber,
        @Size(max=5000) String medicalNotes,
        boolean active) {
}
