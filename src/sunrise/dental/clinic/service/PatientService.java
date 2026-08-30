package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.PatientDao;
import sunrise.dental.clinic.model.Patient;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/** Applies patient validation and coordinates patient persistence. */
public final class PatientService {

    private static final Pattern NAME = Pattern.compile("[\\p{L} .'-]{2,60}");
    private static final Pattern PHONE = Pattern.compile("[+]?[0-9][0-9 ()-]{6,19}");
    private static final Pattern EMAIL =
            Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", Pattern.CASE_INSENSITIVE);

    private final PatientDao patientDao;

    public PatientService() {
        this(new PatientDao());
    }

    PatientService(PatientDao patientDao) {
        this.patientDao = patientDao;
    }

    public List<Patient> findActivePatients(String searchText) throws SQLException {
        return patientDao.findActive(searchText);
    }

    public List<Patient> findArchivedPatients(String searchText) throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist");
        return patientDao.findArchived(searchText);
    }

    public Patient findPatient(long patientId) throws SQLException {
        return patientDao
                .findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient record was not found."));
    }

    public Patient save(Patient patient) throws SQLException {
        Patient cleanPatient = validateAndClean(patient);
        boolean creating = cleanPatient.id() == 0;
        Patient savedPatient =
                creating ? patientDao.insert(cleanPatient) : patientDao.update(cleanPatient);
        AuditService.getInstance()
                .record(
                        creating ? "CREATE" : "UPDATE",
                        "PATIENT",
                        savedPatient.patientNumber(),
                        (creating ? "Registered patient " : "Updated patient ")
                                + savedPatient.fullName());
        return savedPatient;
    }

    public void archive(long patientId) throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist");
        Patient patient = findPatient(patientId);
        if (!patientDao.archive(patientId)) {
            throw new IllegalArgumentException(
                    "Patient record was not found or is already archived.");
        }
        AuditService.getInstance()
                .record(
                        "ARCHIVE",
                        "PATIENT",
                        patient.patientNumber(),
                        "Archived patient " + patient.fullName());
    }

    public void restore(long patientId) throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist");
        if (patientId <= 0) throw new IllegalArgumentException("Select an archived patient.");
        if (!patientDao.restore(patientId))
            throw new IllegalArgumentException("The patient is already active or was not found.");
        AuditService.getInstance().record("PATIENT_RESTORED", "PATIENT", patientId,
                "Restored an archived patient record");
    }

    private Patient validateAndClean(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient details are required.");
        }

        String firstName = required(patient.firstName(), "First name");
        String lastName = required(patient.lastName(), "Last name");
        if (!NAME.matcher(firstName).matches() || !NAME.matcher(lastName).matches()) {
            throw new IllegalArgumentException(
                    "Names may contain letters, spaces, apostrophes and hyphens only.");
        }

        String contact = required(patient.contactNumber(), "Contact number");
        if (!PHONE.matcher(contact).matches()) {
            throw new IllegalArgumentException(
                    "Enter a valid contact number with 7 to 20 characters.");
        }

        LocalDate birthDate = patient.dateOfBirth();
        if (birthDate != null) {
            if (birthDate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Date of birth cannot be in the future.");
            }
            if (Period.between(birthDate, LocalDate.now()).getYears() > 120) {
                throw new IllegalArgumentException("Please check the patient's date of birth.");
            }
        }

        String email = optional(patient.email());
        if (email != null && !EMAIL.matcher(email).matches()) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }

        String gender = optional(patient.gender());
        if (gender != null) {
            gender = gender.toUpperCase(Locale.ROOT);
            if (!List.of("MALE", "FEMALE", "OTHER", "PREFER_NOT_TO_SAY").contains(gender)) {
                throw new IllegalArgumentException("Select a valid gender.");
            }
        }

        return new Patient(
                patient.id(),
                patient.patientNumber(),
                firstName,
                lastName,
                birthDate,
                gender,
                required(patient.addressLine1(), "Address"),
                optional(patient.addressLine2()),
                required(patient.city(), "City"),
                contact,
                email,
                optional(patient.emergencyContactName()),
                optional(patient.emergencyContactNumber()),
                optional(patient.medicalNotes()),
                patient.active(),
                patient.lastVisit());
    }

    private String required(String value, String fieldName) {
        String cleanValue = optional(value);
        if (cleanValue == null) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
        return cleanValue;
    }

    private String optional(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
