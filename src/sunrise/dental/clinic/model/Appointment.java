package sunrise.dental.clinic.model;

import java.time.LocalDateTime;

/** Stores one appointment and the names needed by the schedule table. */
public class Appointment {
    private final long id;
    private final String appointmentNumber;
    private final long patientId;
    private final String patientNumber;
    private final String patientName;
    private final long dentistId;
    private final String dentistName;
    private final Long treatmentId;
    private final String treatmentName;
    private final LocalDateTime scheduledStart;
    private final LocalDateTime scheduledEnd;
    private final String status;
    private final String reason;

    public Appointment(
            long id, String appointmentNumber, long patientId, String patientNumber,
            String patientName, long dentistId, String dentistName, Long treatmentId,
            String treatmentName, LocalDateTime scheduledStart, LocalDateTime scheduledEnd,
            String status, String reason) {
        this.id = id;
        this.appointmentNumber = appointmentNumber;
        this.patientId = patientId;
        this.patientNumber = patientNumber;
        this.patientName = patientName;
        this.dentistId = dentistId;
        this.dentistName = dentistName;
        this.treatmentId = treatmentId;
        this.treatmentName = treatmentName;
        this.scheduledStart = scheduledStart;
        this.scheduledEnd = scheduledEnd;
        this.status = status;
        this.reason = reason;
    }

    public long id() { return id; }
    public String appointmentNumber() { return appointmentNumber; }
    public long patientId() { return patientId; }
    public String patientNumber() { return patientNumber; }
    public String patientName() { return patientName; }
    public long dentistId() { return dentistId; }
    public String dentistName() { return dentistName; }
    public Long treatmentId() { return treatmentId; }
    public String treatmentName() { return treatmentName; }
    public LocalDateTime scheduledStart() { return scheduledStart; }
    public LocalDateTime scheduledEnd() { return scheduledEnd; }
    public String status() { return status; }
    public String reason() { return reason; }
}
