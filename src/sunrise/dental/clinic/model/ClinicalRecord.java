package sunrise.dental.clinic.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Clinical findings and treatment notes for one appointment. */
public record ClinicalRecord(
        long id,
        long appointmentId,
        long patientId,
        long dentistId,
        String findings,
        String treatmentNotes,
        String prescription,
        LocalDate followUpDate,
        String followUpAdvice,
        String status,
        long createdBy,
        LocalDateTime completedAt) {}
