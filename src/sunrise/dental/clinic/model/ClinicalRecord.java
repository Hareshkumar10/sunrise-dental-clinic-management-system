package sunrise.dental.clinic.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Stores the clinical notes for one appointment. */
public class ClinicalRecord {
    private final long id;
    private final long appointmentId;
    private final long patientId;
    private final long dentistId;
    private final String findings;
    private final String treatmentNotes;
    private final String prescription;
    private final LocalDate followUpDate;
    private final String followUpAdvice;
    private final String status;
    private final long createdBy;
    private final LocalDateTime completedAt;

    public ClinicalRecord(
            long id, long appointmentId, long patientId, long dentistId, String findings,
            String treatmentNotes, String prescription, LocalDate followUpDate,
            String followUpAdvice, String status, long createdBy, LocalDateTime completedAt) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.dentistId = dentistId;
        this.findings = findings;
        this.treatmentNotes = treatmentNotes;
        this.prescription = prescription;
        this.followUpDate = followUpDate;
        this.followUpAdvice = followUpAdvice;
        this.status = status;
        this.createdBy = createdBy;
        this.completedAt = completedAt;
    }

    public long id() { return id; }
    public long appointmentId() { return appointmentId; }
    public long patientId() { return patientId; }
    public long dentistId() { return dentistId; }
    public String findings() { return findings; }
    public String treatmentNotes() { return treatmentNotes; }
    public String prescription() { return prescription; }
    public LocalDate followUpDate() { return followUpDate; }
    public String followUpAdvice() { return followUpAdvice; }
    public String status() { return status; }
    public long createdBy() { return createdBy; }
    public LocalDateTime completedAt() { return completedAt; }
}
