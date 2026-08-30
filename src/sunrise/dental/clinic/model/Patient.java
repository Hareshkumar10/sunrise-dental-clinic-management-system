package sunrise.dental.clinic.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Stores one patient record. */
public class Patient {
    private final long id;
    private final String patientNumber;
    private final String firstName;
    private final String lastName;
    private final LocalDate dateOfBirth;
    private final String gender;
    private final String addressLine1;
    private final String addressLine2;
    private final String city;
    private final String contactNumber;
    private final String email;
    private final String emergencyContactName;
    private final String emergencyContactNumber;
    private final String medicalNotes;
    private final boolean active;
    private final LocalDateTime lastVisit;

    public Patient(
            long id, String patientNumber, String firstName, String lastName,
            LocalDate dateOfBirth, String gender, String addressLine1, String addressLine2,
            String city, String contactNumber, String email, String emergencyContactName,
            String emergencyContactNumber, String medicalNotes, boolean active,
            LocalDateTime lastVisit) {
        this.id = id;
        this.patientNumber = patientNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.contactNumber = contactNumber;
        this.email = email;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactNumber = emergencyContactNumber;
        this.medicalNotes = medicalNotes;
        this.active = active;
        this.lastVisit = lastVisit;
    }

    public long id() { return id; }
    public String patientNumber() { return patientNumber; }
    public String firstName() { return firstName; }
    public String lastName() { return lastName; }
    public LocalDate dateOfBirth() { return dateOfBirth; }
    public String gender() { return gender; }
    public String addressLine1() { return addressLine1; }
    public String addressLine2() { return addressLine2; }
    public String city() { return city; }
    public String contactNumber() { return contactNumber; }
    public String email() { return email; }
    public String emergencyContactName() { return emergencyContactName; }
    public String emergencyContactNumber() { return emergencyContactNumber; }
    public String medicalNotes() { return medicalNotes; }
    public boolean active() { return active; }
    public LocalDateTime lastVisit() { return lastVisit; }

    public String fullName() {
        return firstName + " " + lastName;
    }
}
