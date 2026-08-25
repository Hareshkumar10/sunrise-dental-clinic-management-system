package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.AppointmentDao;
import sunrise.dental.clinic.dao.AppointmentDao.DentistOption;
import sunrise.dental.clinic.dao.AppointmentDao.TreatmentOption;
import sunrise.dental.clinic.model.Appointment;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

/** Applies scheduling rules and coordinates appointment persistence. */
public final class AppointmentService {

    private static final LocalTime OPENING_TIME = LocalTime.of(8, 0);
    private static final LocalTime CLOSING_TIME = LocalTime.of(18, 0);
    private static final Set<String> FILTER_STATUSES =
            Set.of(
                    "SCHEDULED",
                    "CONFIRMED",
                    "CHECKED_IN",
                    "IN_PROGRESS",
                    "COMPLETED",
                    "CANCELLED",
                    "NO_SHOW");

    private final AppointmentDao appointmentDao;

    public AppointmentService() {
        this(new AppointmentDao());
    }

    AppointmentService(AppointmentDao appointmentDao) {
        this.appointmentDao = appointmentDao;
    }

    public List<Appointment> findSchedule(LocalDate date, long dentistId, String status)
            throws SQLException {
        if (date == null) throw new IllegalArgumentException("Schedule date is required.");
        String cleanStatus = status == null ? "" : status.trim().toUpperCase();
        if (!cleanStatus.isEmpty() && !FILTER_STATUSES.contains(cleanStatus)) {
            throw new IllegalArgumentException("Unknown appointment status.");
        }
        return appointmentDao.findBySchedule(date, dentistId, cleanStatus);
    }

    public List<DentistOption> getDentists() throws SQLException {
        return appointmentDao.findActiveDentists();
    }

    public List<TreatmentOption> getTreatments() throws SQLException {
        return appointmentDao.findActiveTreatments();
    }

    public boolean isAvailable(
            long dentistId, LocalDateTime start, LocalDateTime end, long excludedAppointmentId)
            throws SQLException {
        validateTime(start, end);
        return appointmentDao.isDentistAvailable(dentistId, start, end, excludedAppointmentId);
    }

    public Appointment save(Appointment appointment) throws SQLException {
        return saveForUser(appointment, SessionContext.requireUserId());
    }

    Appointment saveForUser(Appointment appointment, long userId) throws SQLException {
        validate(appointment);
        if (!appointmentDao.isDentistAvailable(
                appointment.dentistId(),
                appointment.scheduledStart(),
                appointment.scheduledEnd(),
                appointment.id())) {
            throw new IllegalArgumentException(
                    "The dentist already has an appointment during this time.");
        }
        boolean creating = appointment.id() == 0;
        Appointment savedAppointment =
                creating
                        ? appointmentDao.insert(appointment, userId)
                        : appointmentDao.update(appointment, userId);
        AuditService.getInstance()
                .recordForUser(
                        userId,
                        creating ? "CREATE" : "RESCHEDULE",
                        "APPOINTMENT",
                        savedAppointment.appointmentNumber(),
                        (creating ? "Created appointment for " : "Rescheduled appointment for ")
                                + savedAppointment.patientName());
        return savedAppointment;
    }

    public void checkIn(Appointment appointment) throws SQLException {
        if (appointment == null) throw new IllegalArgumentException("Select an appointment first.");
        if (!Set.of("SCHEDULED", "CONFIRMED").contains(appointment.status())) {
            throw new IllegalArgumentException(
                    "Only scheduled or confirmed appointments can be checked in.");
        }
        appointmentDao.changeStatus(
                appointment.id(), "CHECKED_IN", null, SessionContext.requireUserId());
        AuditService.getInstance()
                .record(
                        "STATUS_CHANGE",
                        "APPOINTMENT",
                        appointment.appointmentNumber(),
                        "Checked in appointment for " + appointment.patientName());
    }

    public void cancel(Appointment appointment, String reason) throws SQLException {
        if (appointment == null) throw new IllegalArgumentException("Select an appointment first.");
        if (Set.of("COMPLETED", "CANCELLED").contains(appointment.status())) {
            throw new IllegalArgumentException("This appointment can no longer be cancelled.");
        }
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("A cancellation reason is required.");
        }
        appointmentDao.changeStatus(
                appointment.id(), "CANCELLED", reason.trim(), SessionContext.requireUserId());
        AuditService.getInstance()
                .record(
                        "CANCEL",
                        "APPOINTMENT",
                        appointment.appointmentNumber(),
                        "Cancelled appointment: " + reason.trim());
    }

    private void validate(Appointment appointment) {
        if (appointment == null)
            throw new IllegalArgumentException("Appointment details are required.");
        if (appointment.patientId() <= 0) throw new IllegalArgumentException("Select a patient.");
        if (appointment.dentistId() <= 0) throw new IllegalArgumentException("Select a dentist.");
        if (appointment.treatmentId() == null || appointment.treatmentId() <= 0) {
            throw new IllegalArgumentException("Select a treatment.");
        }
        validateTime(appointment.scheduledStart(), appointment.scheduledEnd());
        if (appointment.scheduledStart().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("An appointment cannot be scheduled in the past.");
        }
        if (appointment.reason() != null && appointment.reason().trim().length() > 500) {
            throw new IllegalArgumentException("Reason must not exceed 500 characters.");
        }
    }

    private void validateTime(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null || !end.isAfter(start)) {
            throw new IllegalArgumentException("Select a valid appointment date and time.");
        }
        if (start.toLocalTime().isBefore(OPENING_TIME)
                || end.toLocalTime().isAfter(CLOSING_TIME)
                || !start.toLocalDate().equals(end.toLocalDate())) {
            throw new IllegalArgumentException(
                    "Appointments must be between 08:00 and 18:00 on one day.");
        }
    }
}
