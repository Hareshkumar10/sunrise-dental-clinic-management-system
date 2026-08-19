package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.time.LocalDateTime;

public final class Appointment {
    private final Long id;
    private final String appointmentNumber;
    private final Long patientId;
    private final Long dentistId;
    private final Long primaryTreatmentId;
    private final LocalDateTime scheduledStart;
    private final LocalDateTime scheduledEnd;
    private final AppointmentStatus status;
    private final String reason;
    private final String clinicalNotes;
    private final String cancellationReason;
    private final Long createdBy;

    public Appointment(Long id, String appointmentNumber, Long patientId, Long dentistId,
                       Long primaryTreatmentId, LocalDateTime scheduledStart, LocalDateTime scheduledEnd,
                       AppointmentStatus status, String reason, String clinicalNotes,
                       String cancellationReason, Long createdBy) {
        if (patientId == null || dentistId == null || createdBy == null) {
            throw new IllegalArgumentException("Patient, dentist and creator are required");
        }
        if (scheduledStart == null || scheduledEnd == null || !scheduledEnd.isAfter(scheduledStart)) {
            throw new IllegalArgumentException("Appointment end must be after its start");
        }
        if (status == null) {
            throw new IllegalArgumentException("Appointment status is required");
        }
        String cleanCancellationReason = DomainValidation.optional(cancellationReason, "Cancellation reason", 255);
        if (status == AppointmentStatus.CANCELLED && cleanCancellationReason == null) {
            throw new IllegalArgumentException("Cancellation reason is required for a cancelled appointment");
        }
        this.id = id;
        this.appointmentNumber = DomainValidation.required(appointmentNumber, "Appointment number", 24);
        this.patientId = patientId;
        this.dentistId = dentistId;
        this.primaryTreatmentId = primaryTreatmentId;
        this.scheduledStart = scheduledStart;
        this.scheduledEnd = scheduledEnd;
        this.status = status;
        this.reason = DomainValidation.optional(reason, "Reason", 500);
        this.clinicalNotes = DomainValidation.optional(clinicalNotes, "Clinical notes", 5000);
        this.cancellationReason = cleanCancellationReason;
        this.createdBy = createdBy;
    }

    public boolean overlaps(Appointment other) {
        return dentistId.equals(other.dentistId)
                && status != AppointmentStatus.CANCELLED && status != AppointmentStatus.NO_SHOW
                && other.status != AppointmentStatus.CANCELLED && other.status != AppointmentStatus.NO_SHOW
                && scheduledStart.isBefore(other.scheduledEnd) && scheduledEnd.isAfter(other.scheduledStart);
    }

    public Long getId() { return id; }
    public String getAppointmentNumber() { return appointmentNumber; }
    public Long getPatientId() { return patientId; }
    public Long getDentistId() { return dentistId; }
    public Long getPrimaryTreatmentId() { return primaryTreatmentId; }
    public LocalDateTime getScheduledStart() { return scheduledStart; }
    public LocalDateTime getScheduledEnd() { return scheduledEnd; }
    public AppointmentStatus getStatus() { return status; }
    public String getReason() { return reason; }
    public String getClinicalNotes() { return clinicalNotes; }
    public String getCancellationReason() { return cancellationReason; }
    public Long getCreatedBy() { return createdBy; }
}
