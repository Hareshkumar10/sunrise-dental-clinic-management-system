package sunrise.dental.clinic.service;

import sunrise.dental.clinic.database.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Loads the dashboard summary and daily appointment schedule from MySQL. */
public final class DashboardService {

    public record Summary(
            long appointmentCount,
            long patientCount,
            long pendingPaymentCount,
            BigDecimal revenue) {}

    public record ScheduleRow(
            LocalDateTime scheduledStart,
            String appointmentNumber,
            String patientName,
            String dentistName,
            String treatmentName,
            String status) {}

    public record DashboardData(LocalDate date, Summary summary, List<ScheduleRow> schedule) {}

    public DashboardData load(LocalDate date) throws SQLException {
        if (date == null) {
            throw new IllegalArgumentException("Dashboard date is required.");
        }

        try (Connection connection = DatabaseConnection.getConnection()) {
            Summary summary = loadSummary(connection, date);
            List<ScheduleRow> schedule = loadSchedule(connection, date);
            return new DashboardData(date, summary, List.copyOf(schedule));
        }
    }

    private Summary loadSummary(Connection connection, LocalDate date) throws SQLException {
        String sql =
                """
                SELECT
                    (SELECT COUNT(*) FROM appointments
                     WHERE DATE(scheduled_start) = ?) AS appointment_count,
                    (SELECT COUNT(*) FROM patients
                     WHERE active = TRUE) AS patient_count,
                    (SELECT COUNT(*) FROM bills
                     WHERE payment_status IN ('UNPAID', 'PARTIALLY_PAID')) AS pending_payment_count,
                    (SELECT COALESCE(SUM(amount), 0) FROM payments
                     WHERE payment_status = 'COMPLETED'
                       AND DATE(paid_at) = ?) AS revenue
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(date));
            statement.setDate(2, Date.valueOf(date));

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Dashboard summary was not returned.");
                }
                return new Summary(
                        result.getLong("appointment_count"),
                        result.getLong("patient_count"),
                        result.getLong("pending_payment_count"),
                        result.getBigDecimal("revenue"));
            }
        }
    }

    private List<ScheduleRow> loadSchedule(Connection connection, LocalDate date)
            throws SQLException {
        String sql =
                """
                SELECT a.scheduled_start, a.appointment_number,
                       CONCAT(p.first_name, ' ', p.last_name) AS patient_name,
                       d.full_name AS dentist_name,
                       COALESCE(t.treatment_name, 'General appointment') AS treatment_name,
                       a.status
                FROM appointments a
                JOIN patients p ON p.patient_id = a.patient_id
                JOIN dentists d ON d.dentist_id = a.dentist_id
                LEFT JOIN treatments t ON t.treatment_id = a.primary_treatment_id
                WHERE DATE(a.scheduled_start) = ?
                ORDER BY a.scheduled_start
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(date));
            try (ResultSet result = statement.executeQuery()) {
                List<ScheduleRow> rows = new ArrayList<>();
                while (result.next()) {
                    rows.add(
                            new ScheduleRow(
                                    result.getTimestamp("scheduled_start").toLocalDateTime(),
                                    result.getString("appointment_number"),
                                    result.getString("patient_name"),
                                    result.getString("dentist_name"),
                                    result.getString("treatment_name"),
                                    result.getString("status")));
                }
                return rows;
            }
        }
    }
}
