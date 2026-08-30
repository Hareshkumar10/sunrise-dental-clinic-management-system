package sunrise.dental.clinic.service;

import sunrise.dental.clinic.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Reads report data from the database. */
public final class ReportService {
    public static final class Report {
        private final String[] columns;
        private final List<Object[]> rows;

        public Report(String[] columns, List<Object[]> rows) {
            this.columns = columns;
            this.rows = rows;
        }

        public String[] getColumns() {
            return columns;
        }

        public List<Object[]> getRows() {
            return rows;
        }
    }

    public Report generate(String type, LocalDate from, LocalDate to) throws SQLException {
        AccessControl.requireRole("Administrator");
        if ("Daily appointments".equals(type)) {
            return dailyAppointments(from, to);
        }
        if ("Revenue summary".equals(type)) {
            return revenueSummary(from, to);
        }
        if ("Treatment activity".equals(type)) {
            return treatmentActivity(from, to);
        }
        if ("Dentist workload".equals(type)) {
            return dentistWorkload(from, to);
        }
        throw new IllegalArgumentException("Unknown report type.");
    }

    private Report dailyAppointments(LocalDate from, LocalDate to) throws SQLException {
        String sql =
                "SELECT DATE(scheduled_start), COUNT(*), SUM(status='COMPLETED'),"
                        + " SUM(status='CANCELLED') FROM appointments"
                        + " WHERE DATE(scheduled_start) BETWEEN ? AND ?"
                        + " GROUP BY DATE(scheduled_start) ORDER BY 1";
        return query(
                new String[] {"Date", "Appointments", "Completed", "Cancelled"}, sql, from, to);
    }

    private Report revenueSummary(LocalDate from, LocalDate to) throws SQLException {
        String sql =
                "SELECT DATE(issued_at), COUNT(*), SUM(total_amount), SUM(amount_paid)"
                        + " FROM bills WHERE DATE(issued_at) BETWEEN ? AND ?"
                        + " AND payment_status <> 'VOID'"
                        + " GROUP BY DATE(issued_at) ORDER BY 1";
        return query(
                new String[] {"Date", "Invoices", "Billed (LKR)", "Paid (LKR)"}, sql, from, to);
    }

    private Report treatmentActivity(LocalDate from, LocalDate to) throws SQLException {
        String sql =
                "SELECT COALESCE(t.treatment_name, 'General'), COUNT(*),"
                        + " SUM(a.status='COMPLETED') FROM appointments a"
                        + " LEFT JOIN treatments t ON t.treatment_id = a.primary_treatment_id"
                        + " WHERE DATE(a.scheduled_start) BETWEEN ? AND ?"
                        + " GROUP BY t.treatment_id, t.treatment_name ORDER BY 2 DESC";
        return query(new String[] {"Treatment", "Appointments", "Completed"}, sql, from, to);
    }

    private Report dentistWorkload(LocalDate from, LocalDate to) throws SQLException {
        String sql =
                "SELECT d.full_name, COUNT(*), SUM(a.status='COMPLETED')"
                        + " FROM appointments a"
                        + " JOIN dentists d ON d.dentist_id = a.dentist_id"
                        + " WHERE DATE(a.scheduled_start) BETWEEN ? AND ?"
                        + " GROUP BY d.dentist_id, d.full_name ORDER BY 2 DESC";
        return query(new String[] {"Dentist", "Appointments", "Completed"}, sql, from, to);
    }

    private Report query(String[] columns, String sql, LocalDate from, LocalDate to)
            throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setDate(1, Date.valueOf(from));
            p.setDate(2, Date.valueOf(to));
            try (ResultSet r = p.executeQuery()) {
                List<Object[]> rows = new ArrayList<>();
                while (r.next()) {
                    Object[] row = new Object[columns.length];
                    for (int i = 0; i < row.length; i++) {
                        row[i] = r.getObject(i + 1);
                    }
                    rows.add(row);
                }
                return new Report(columns, rows);
            }
        }
    }
}
