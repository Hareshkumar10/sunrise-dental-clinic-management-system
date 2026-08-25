package sunrise.dental.clinic.model;

import java.time.LocalDateTime;

/** An appointment with the display values required by the schedule. */
public record Appointment(
        long id,
        String appointmentNumber,
        long patientId,
        String patientNumber,
        String patientName,
        long dentistId,
        String dentistName,
        Long treatmentId,
        String treatmentName,
        LocalDateTime scheduledStart,
        LocalDateTime scheduledEnd,
        String status,
        String reason) {}
