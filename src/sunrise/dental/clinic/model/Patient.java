package sunrise.dental.clinic.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** A patient record stored by the clinic. */
public record Patient(
        long id,
        String patientNumber,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String gender,
        String addressLine1,
        String addressLine2,
        String city,
        String contactNumber,
        String email,
        String emergencyContactName,
        String emergencyContactNumber,
        String medicalNotes,
        boolean active,
        LocalDateTime lastVisit) {

    public String fullName() {
        return firstName + " " + lastName;
    }
}
