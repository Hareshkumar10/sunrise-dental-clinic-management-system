package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.ClinicalRecordDao;
import sunrise.dental.clinic.dao.ClinicalRecordDao.ClinicalAppointment;
import sunrise.dental.clinic.model.ClinicalRecord;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/** Controls draft, completion and amendment rules for clinical records. */
public final class ClinicalRecordService {

    private final ClinicalRecordDao recordDao = new ClinicalRecordDao();

    public List<ClinicalAppointment> getAppointments() throws SQLException {
        AccessControl.requireRole("Administrator", "Dentist");
        long dentistUserId = "Dentist".equalsIgnoreCase(SessionContext.getRole())
                ? SessionContext.requireUserId() : 0;
        return recordDao.findClinicalAppointments(dentistUserId);
    }

    public Optional<ClinicalRecord> findByAppointment(long appointmentId) throws SQLException {
        return recordDao.findByAppointment(appointmentId);
    }

    public ClinicalRecord saveDraft(ClinicalRecord record) throws SQLException {
        AccessControl.requireRole("Administrator", "Dentist");
        return saveDraftForUser(record, SessionContext.requireUserId());
    }

    ClinicalRecord saveDraftForUser(ClinicalRecord record, long userId) throws SQLException {
        validateNotes(record);
        ClinicalRecord draft =
                new ClinicalRecord(
                        record.id(),
                        record.appointmentId(),
                        record.patientId(),
                        record.dentistId(),
                        record.findings().trim(),
                        record.treatmentNotes().trim(),
                        optional(record.prescription()),
                        record.followUpDate(),
                        optional(record.followUpAdvice()),
                        "DRAFT",
                        userId,
                        null);
        ClinicalRecord savedRecord = recordDao.saveDraft(draft);
        AuditService.getInstance()
                .recordForUser(
                        userId,
                        "SAVE_DRAFT",
                        "CLINICAL_RECORD",
                        savedRecord.id(),
                        "Saved clinical draft for appointment " + savedRecord.appointmentId());
        return savedRecord;
    }

    public ClinicalRecord complete(ClinicalRecord record) throws SQLException {
        AccessControl.requireRole("Administrator", "Dentist");
        ClinicalRecord saved = saveDraft(record);
        recordDao.complete(saved.id());
        ClinicalRecord completedRecord =
                recordDao.findByAppointment(saved.appointmentId()).orElseThrow();
        AuditService.getInstance()
                .record(
                        "COMPLETE",
                        "CLINICAL_RECORD",
                        completedRecord.id(),
                        "Completed clinical record for appointment "
                                + completedRecord.appointmentId());
        return completedRecord;
    }

    public void addAmendment(long recordId, String amendment, String reason) throws SQLException {
        AccessControl.requireRole("Administrator", "Dentist");
        if (amendment == null || amendment.isBlank())
            throw new IllegalArgumentException("Amendment text is required.");
        if (reason == null || reason.isBlank())
            throw new IllegalArgumentException("Amendment reason is required.");
        recordDao.addAmendment(
                recordId, amendment.trim(), reason.trim(), SessionContext.requireUserId());
        AuditService.getInstance()
                .record(
                        "AMEND",
                        "CLINICAL_RECORD",
                        recordId,
                        "Added clinical amendment: " + reason.trim());
    }

    public List<String> getAmendments(long recordId) throws SQLException {
        AccessControl.requireRole("Administrator", "Dentist");
        if (recordId <= 0) throw new IllegalArgumentException("Select a clinical record.");
        return recordDao.findAmendments(recordId);
    }

    private void validateNotes(ClinicalRecord record) {
        if (record == null || record.appointmentId() <= 0)
            throw new IllegalArgumentException("Select an appointment.");
        if (record.findings() == null || record.findings().isBlank())
            throw new IllegalArgumentException("Clinical findings are required.");
        if (record.treatmentNotes() == null || record.treatmentNotes().isBlank())
            throw new IllegalArgumentException("Treatment notes are required.");
        LocalDate followUp = record.followUpDate();
        if (followUp != null && followUp.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Follow-up date cannot be in the past.");
        if (record.followUpAdvice() != null && record.followUpAdvice().trim().length() > 500)
            throw new IllegalArgumentException("Follow-up advice must not exceed 500 characters.");
    }

    private String optional(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
