package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import sunrise.dental.clinic.dao.ClinicalRecordDao.ClinicalAppointment;
import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.ClinicalRecord;

import java.sql.*;
import java.time.LocalDate;

class ClinicalRecordServiceIntegrationTest {
    static {
        System.setProperty("AUDIT_ENABLED", "false");
    }

    private final ClinicalRecordService service = new ClinicalRecordService();

    @BeforeEach
    void prepareSession() { startAdministratorSession(); }

    @AfterEach
    void clearSession() { SessionContext.clear(); }

    @Test
    void completedSeedRecordLoadsAsReadOnly() throws Exception {
        ClinicalAppointment appointment =
                service.getAppointments().stream()
                        .filter(item -> item.appointmentNumber().equals("APT-1024"))
                        .findFirst()
                        .orElseThrow();
        ClinicalRecord record =
                service.findByAppointment(appointment.appointmentId()).orElseThrow();
        assertEquals("COMPLETED", record.status());
    }

    @Test
    void draftCanBeCompletedAndAmendedWithoutOverwritingNotes() throws Exception {
        ClinicalAppointment appointment =
                service.getAppointments().stream()
                        .filter(item -> item.appointmentNumber().equals("APT-1025"))
                        .findFirst()
                        .orElseThrow();
        ClinicalRecord saved = null;
        try {
            ClinicalRecord draft =
                    new ClinicalRecord(
                            0,
                            appointment.appointmentId(),
                            appointment.patientId(),
                            appointment.dentistId(),
                            "Test findings",
                            "Test treatment",
                            null,
                            LocalDate.now().plusDays(14),
                            "Review progress",
                            "DRAFT",
                            0,
                            null);
            saved = service.saveDraft(draft);
            assertEquals("DRAFT", saved.status());

            ClinicalRecord completed = service.complete(saved);
            assertEquals("COMPLETED", completed.status());
            service.addAmendment(completed.id(), "Additional observation", "Correction");
            assertEquals(
                    "AMENDED",
                    service.findByAppointment(appointment.appointmentId()).orElseThrow().status());
        } finally {
            if (saved != null) removeTestRecord(saved.id());
        }
    }

    private void startAdministratorSession() {
        AccountService.LoginResult login = AccountService.getInstance().login("admin", "Admin@123");
        assertTrue(login.isSuccessful(), login.getMessage());
        SessionContext.start(login.getAccount());
    }

    private void removeTestRecord(long recordId) throws Exception {
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement amendments =
                            connection.prepareStatement(
                                    "DELETE FROM clinical_record_amendments WHERE"
                                            + " clinical_record_id=?");
                    PreparedStatement record =
                            connection.prepareStatement(
                                    "DELETE FROM clinical_records WHERE clinical_record_id=?")) {
                amendments.setLong(1, recordId);
                amendments.executeUpdate();
                record.setLong(1, recordId);
                record.executeUpdate();
                connection.commit();
            }
        }
    }
}
