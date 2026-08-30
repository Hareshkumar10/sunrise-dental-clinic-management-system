package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sunrise.dental.clinic.dao.AppointmentDao.DentistOption;
import sunrise.dental.clinic.dao.AppointmentDao.TreatmentOption;
import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Appointment;
import sunrise.dental.clinic.model.Patient;

import java.sql.*;
import java.time.*;
import java.util.List;

class AppointmentServiceIntegrationTest {
    static {
        System.setProperty("AUDIT_ENABLED", "false");
    }

    private final AppointmentService service = new AppointmentService();

    @Test
    void seededDailyScheduleLoadsAndDetectsConflict() throws Exception {
        List<Appointment> schedule = service.findSchedule(LocalDate.of(2026, 8, 22), 0, "");
        assertEquals(4, schedule.size());
        Appointment first = schedule.getFirst();
        assertFalse(
                service.isAvailable(
                        first.dentistId(), first.scheduledStart(), first.scheduledEnd(), 0));
    }

    @Test
    void patientAppointmentHistoryLoads() throws Exception {
        List<Appointment> history = service.findPatientHistory(1);
        assertFalse(history.isEmpty());
        for (Appointment appointment : history) {
            assertEquals(1, appointment.patientId());
        }
    }

    @Test
    void appointmentCanBeCreatedAndRescheduled() throws Exception {
        Patient patient = new PatientService().findActivePatients("PT-0248").getFirst();
        DentistOption dentist = service.getDentists().getFirst();
        TreatmentOption treatment = service.getTreatments().getFirst();
        LocalDateTime start = LocalDate.now().plusDays(30).atTime(11, 0);
        Appointment created = null;
        try {
            Appointment newAppointment = appointment(0, null, patient, dentist, treatment, start);
            created = service.saveForUser(newAppointment, adminId());
            assertEquals("SCHEDULED", created.status());
            assertTrue(created.appointmentNumber().startsWith("APT-"));

            LocalDateTime changedStart = start.plusHours(2);
            Appointment changed =
                    appointment(
                            created.id(),
                            created.appointmentNumber(),
                            patient,
                            dentist,
                            treatment,
                            changedStart);
            Appointment updated = service.saveForUser(changed, adminId());
            assertEquals(changedStart, updated.scheduledStart());
        } finally {
            if (created != null) removeTestAppointment(created.id());
        }
    }

    private Appointment appointment(
            long id,
            String number,
            Patient patient,
            DentistOption dentist,
            TreatmentOption treatment,
            LocalDateTime start) {
        return new Appointment(
                id,
                number,
                patient.id(),
                patient.patientNumber(),
                patient.fullName(),
                dentist.id(),
                dentist.name(),
                treatment.id(),
                treatment.name(),
                start,
                start.plusMinutes(treatment.estimatedMinutes()),
                "SCHEDULED",
                "Integration test");
    }

    private long adminId() throws Exception {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                "SELECT user_id FROM users WHERE username = 'admin'");
                ResultSet result = statement.executeQuery()) {
            assertTrue(result.next());
            return result.getLong(1);
        }
    }

    private void removeTestAppointment(long appointmentId) throws Exception {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                "DELETE FROM appointments WHERE appointment_id = ?")) {
            statement.setLong(1, appointmentId);
            statement.executeUpdate();
        }
    }
}
