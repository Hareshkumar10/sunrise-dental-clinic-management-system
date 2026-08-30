package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.List;

class PatientServiceIntegrationTest {
    static {
        System.setProperty("AUDIT_ENABLED", "false");
    }

    private final PatientService service = new PatientService();

    @BeforeEach
    void startAdministratorSession() {
        AccountService.LoginResult login = AccountService.getInstance().login("admin", "Admin@123");
        assertTrue(login.isSuccessful(), login.getMessage());
        SessionContext.start(login.getAccount());
    }

    @AfterEach
    void clearSession() { SessionContext.clear(); }

    @Test
    void seededPatientsCanBeSearched() throws Exception {
        List<Patient> patients = service.findActivePatients("Nadeesha");
        assertEquals(1, patients.size());
        assertEquals("PT-0248", patients.getFirst().patientNumber());
    }

    @Test
    void patientCanBeCreatedUpdatedAndArchived() throws Exception {
        Patient created = null;
        try {
            created = service.save(patient(0, null, "Test", "Patient", "0771234567"));
            assertTrue(created.id() > 0);
            assertTrue(created.patientNumber().startsWith("PT-"));

            Patient changed =
                    patient(created.id(), created.patientNumber(), "Test", "Updated", "0777654321");
            Patient updated = service.save(changed);
            assertEquals("Updated", updated.lastName());
            assertEquals("0777654321", updated.contactNumber());

            service.archive(created.id());
            assertTrue(service.findActivePatients(created.patientNumber()).isEmpty());
        } finally {
            if (created != null) {
                removeTestPatient(created.id());
            }
        }
    }

    @Test
    void invalidPatientDetailsAreRejectedBeforeDatabaseWrite() {
        Patient invalid = patient(0, null, "Test", "Patient", "12");
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> service.save(invalid));
        assertTrue(exception.getMessage().contains("contact number"));
    }

    private Patient patient(
            long id, String number, String firstName, String lastName, String contactNumber) {
        return new Patient(
                id,
                number,
                firstName,
                lastName,
                LocalDate.of(1990, 1, 1),
                "PREFER_NOT_TO_SAY",
                "1 Test Road",
                null,
                "Colombo",
                contactNumber,
                "test.patient@example.com",
                null,
                null,
                "Integration test",
                true,
                null);
    }

    private void removeTestPatient(long patientId) throws Exception {
        String sql = "DELETE FROM patients WHERE patient_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, patientId);
            statement.executeUpdate();
        }
    }
}
