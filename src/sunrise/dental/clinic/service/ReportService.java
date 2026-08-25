package sunrise.dental.clinic.service;

import sunrise.dental.clinic.database.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Reads report data from the database. */
public final class ReportService {
    public record Report(String[] columns, List<Object[]> rows) {}

    public Report generate(String type, LocalDate from, LocalDate to) throws SQLException {
        return switch (type) {
            case "Daily appointments" ->
                    query(
                            new String[] {"Date", "Appointments", "Completed", "Cancelled"},
                            "SELECT"
                                + " DATE(scheduled_start),COUNT(*),SUM(status='COMPLETED'),SUM(status='CANCELLED')"
                                + " FROM appointments WHERE DATE(scheduled_start) BETWEEN ? AND ?"
                                + " GROUP BY DATE(scheduled_start) ORDER BY 1",
                            from,
                            to);
            case "Revenue summary" ->
                    query(
                            new String[] {"Date", "Invoices", "Billed (LKR)", "Paid (LKR)"},
                            "SELECT DATE(issued_at),COUNT(*),SUM(total_amount),SUM(amount_paid)"
                                    + " FROM bills WHERE DATE(issued_at) BETWEEN ? AND ? AND"
                                    + " payment_status<>'VOID' GROUP BY DATE(issued_at) ORDER BY 1",
                            from,
                            to);
            case "Treatment activity" ->
                    query(
                            new String[] {"Treatment", "Appointments", "Completed"},
                            "SELECT"
                                + " COALESCE(t.treatment_name,'General'),COUNT(*),SUM(a.status='COMPLETED')"
                                + " FROM appointments a LEFT JOIN treatments t ON"
                                + " t.treatment_id=a.primary_treatment_id WHERE"
                                + " DATE(a.scheduled_start) BETWEEN ? AND ? GROUP BY"
                                + " t.treatment_id,t.treatment_name ORDER BY 2 DESC",
                            from,
                            to);
            case "Dentist workload" ->
                    query(
                            new String[] {"Dentist", "Appointments", "Completed"},
                            "SELECT d.full_name,COUNT(*),SUM(a.status='COMPLETED') FROM"
                                    + " appointments a JOIN dentists d ON d.dentist_id=a.dentist_id"
                                    + " WHERE DATE(a.scheduled_start) BETWEEN ? AND ? GROUP BY"
                                    + " d.dentist_id,d.full_name ORDER BY 2 DESC",
                            from,
                            to);
            default -> throw new IllegalArgumentException("Unknown report type.");
        };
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
                    for (int i = 0; i < row.length; i++) row[i] = r.getObject(i + 1);
                    rows.add(row);
                }
                return new Report(columns, rows);
            }
        }
    }
}
