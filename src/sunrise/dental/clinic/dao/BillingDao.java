package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Bill;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Executes invoice and payment operations with transactional balance updates. */
public final class BillingDao {

    public static class PaymentRow {
        private final String receiptNumber;
        private final BigDecimal amount;
        private final String method;
        private final String reference;
        private final java.time.LocalDateTime paidAt;

        public PaymentRow(String receiptNumber, BigDecimal amount, String method,
                String reference, java.time.LocalDateTime paidAt) {
            this.receiptNumber = receiptNumber;
            this.amount = amount;
            this.method = method;
            this.reference = reference;
            this.paidAt = paidAt;
        }
        public String receiptNumber() { return receiptNumber; }
        public BigDecimal amount() { return amount; }
        public String method() { return method; }
        public String reference() { return reference; }
        public java.time.LocalDateTime paidAt() { return paidAt; }
    }

    public static class BillableAppointment {
        private final long id;
        private final String number;
        private final String patientName;
        private final Long treatmentId;
        private final String treatmentName;
        private final BigDecimal standardFee;
        private final BigDecimal consultationFee;

        public BillableAppointment(long id, String number, String patientName, Long treatmentId,
                String treatmentName, BigDecimal standardFee, BigDecimal consultationFee) {
            this.id = id;
            this.number = number;
            this.patientName = patientName;
            this.treatmentId = treatmentId;
            this.treatmentName = treatmentName;
            this.standardFee = standardFee;
            this.consultationFee = consultationFee;
        }

        public long id() { return id; }
        public String number() { return number; }
        public String patientName() { return patientName; }
        public Long treatmentId() { return treatmentId; }
        public String treatmentName() { return treatmentName; }
        public BigDecimal standardFee() { return standardFee; }
        public BigDecimal consultationFee() { return consultationFee; }

        @Override
        public String toString() {
            return number + " — " + patientName;
        }
    }

    public static class BillingSummary {
        private final BigDecimal outstanding;
        private final BigDecimal collectedToday;
        private final long invoiceCountToday;

        public BillingSummary(BigDecimal outstanding, BigDecimal collectedToday,
                long invoiceCountToday) {
            this.outstanding = outstanding;
            this.collectedToday = collectedToday;
            this.invoiceCountToday = invoiceCountToday;
        }

        public BigDecimal outstanding() { return outstanding; }
        public BigDecimal collectedToday() { return collectedToday; }
        public long invoiceCountToday() { return invoiceCountToday; }
    }

    private static final String SELECT_BILL =
            """
            SELECT b.bill_id,b.bill_number,b.appointment_id,a.appointment_number,
                   p.patient_number,CONCAT(p.first_name,' ',p.last_name) patient_name,
                   b.consultation_fee,b.treatment_subtotal,b.discount_amount,b.total_amount,
                   b.amount_paid,b.payment_status,b.issued_at,
                   (SELECT pay.receipt_number FROM payments pay
                    WHERE pay.bill_id=b.bill_id AND pay.payment_status='COMPLETED'
                    ORDER BY pay.paid_at DESC LIMIT 1) latest_receipt
            FROM bills b JOIN appointments a ON a.appointment_id=b.appointment_id
            JOIN patients p ON p.patient_id=a.patient_id
            """;

    public List<Bill> findBills(String search, String status) throws SQLException {
        String sql =
                SELECT_BILL
                        + """
                        WHERE (?='' OR b.bill_number LIKE ? OR a.appointment_number LIKE ?
                               OR p.patient_number LIKE ? OR CONCAT(p.first_name,' ',p.last_name) LIKE ?)
                          AND (?='' OR b.payment_status=?)
                        ORDER BY b.issued_at DESC
                        """;
        String term = search == null ? "" : search.trim();
        String pattern = "%" + term + "%";
        String cleanStatus = status == null ? "" : status;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, term);
            for (int i = 2; i <= 5; i++) statement.setString(i, pattern);
            statement.setString(6, cleanStatus);
            statement.setString(7, cleanStatus);
            try (ResultSet result = statement.executeQuery()) {
                List<Bill> bills = new ArrayList<>();
                while (result.next()) bills.add(map(result));
                return bills;
            }
        }
    }

    public Optional<Bill> findById(long billId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(SELECT_BILL + " WHERE b.bill_id=?")) {
            statement.setLong(1, billId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        }
    }

    public List<BillableAppointment> findUnbilledAppointments() throws SQLException {
        String sql =
                """
                SELECT a.appointment_id,a.appointment_number,CONCAT(p.first_name,' ',p.last_name) patient_name,
                       t.treatment_id,COALESCE(t.treatment_name,'General appointment') treatment_name,
                       COALESCE(t.standard_fee,0) standard_fee,d.consultation_fee
                FROM appointments a JOIN patients p ON p.patient_id=a.patient_id
                JOIN dentists d ON d.dentist_id=a.dentist_id
                LEFT JOIN treatments t ON t.treatment_id=a.primary_treatment_id
                LEFT JOIN bills b ON b.appointment_id=a.appointment_id
                WHERE b.bill_id IS NULL AND a.status NOT IN ('CANCELLED','NO_SHOW')
                ORDER BY a.scheduled_start DESC
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            List<BillableAppointment> items = new ArrayList<>();
            while (result.next()) {
                long treatment = result.getLong("treatment_id");
                boolean noTreatment = result.wasNull();
                items.add(
                        new BillableAppointment(
                                result.getLong("appointment_id"),
                                result.getString("appointment_number"),
                                result.getString("patient_name"),
                                noTreatment ? null : treatment,
                                result.getString("treatment_name"),
                                result.getBigDecimal("standard_fee"),
                                result.getBigDecimal("consultation_fee")));
            }
            return items;
        }
    }

    public Bill createInvoice(
            BillableAppointment appointment,
            BigDecimal treatmentAmount,
            BigDecimal consultationFee,
            BigDecimal discount,
            long userId)
            throws SQLException {
        BigDecimal total = treatmentAmount.add(consultationFee).subtract(discount);
        String billSql =
                """
                INSERT INTO bills(bill_number,appointment_id,consultation_fee,treatment_subtotal,
                    discount_amount,total_amount,amount_paid,payment_status,issued_by)
                VALUES(?,?,?,?,?,?,0,'UNPAID',?)
                """;
        String itemSql =
                "INSERT INTO bill_items(bill_id,treatment_id,description,quantity,unit_price)"
                        + " VALUES(?,?,?,1,?)";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                long billId;
                try (PreparedStatement bill =
                        connection.prepareStatement(billSql, Statement.RETURN_GENERATED_KEYS)) {
                    bill.setString(1, nextBillNumber(connection));
                    bill.setLong(2, appointment.id());
                    bill.setBigDecimal(3, consultationFee);
                    bill.setBigDecimal(4, treatmentAmount);
                    bill.setBigDecimal(5, discount);
                    bill.setBigDecimal(6, total);
                    bill.setLong(7, userId);
                    bill.executeUpdate();
                    try (ResultSet keys = bill.getGeneratedKeys()) {
                        if (!keys.next())
                            throw new SQLException("Invoice number was not generated.");
                        billId = keys.getLong(1);
                    }
                }
                try (PreparedStatement item = connection.prepareStatement(itemSql)) {
                    item.setLong(1, billId);
                    if (appointment.treatmentId() == null) item.setNull(2, Types.BIGINT);
                    else item.setLong(2, appointment.treatmentId());
                    item.setString(3, appointment.treatmentName());
                    item.setBigDecimal(4, treatmentAmount);
                    item.executeUpdate();
                }
                connection.commit();
                return findById(billId).orElseThrow();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public String recordPayment(
            long billId, BigDecimal amount, String method, String reference, long userId)
            throws SQLException {
        String lockSql =
                "SELECT total_amount,amount_paid,payment_status FROM bills WHERE bill_id=? FOR"
                        + " UPDATE";
        String paymentSql =
                "INSERT INTO"
                    + " payments(receipt_number,bill_id,amount,payment_method,reference_number,paid_by)"
                    + " VALUES(?,?,?,?,?,?)";
        String updateSql =
                "UPDATE bills SET amount_paid=?,payment_status=?,payment_method=? WHERE bill_id=?";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                BigDecimal total, paid;
                try (PreparedStatement lock = connection.prepareStatement(lockSql)) {
                    lock.setLong(1, billId);
                    try (ResultSet result = lock.executeQuery()) {
                        if (!result.next()) throw new SQLException("Invoice was not found.");
                        if ("VOID".equals(result.getString("payment_status")))
                            throw new SQLException("A void invoice cannot receive payment.");
                        total = result.getBigDecimal("total_amount");
                        paid = result.getBigDecimal("amount_paid");
                    }
                }
                BigDecimal newPaid = paid.add(amount);
                if (newPaid.compareTo(total) > 0)
                    throw new SQLException("Payment exceeds the outstanding balance.");
                String receipt = nextReceiptNumber(connection);
                try (PreparedStatement payment = connection.prepareStatement(paymentSql)) {
                    payment.setString(1, receipt);
                    payment.setLong(2, billId);
                    payment.setBigDecimal(3, amount);
                    payment.setString(4, method);
                    payment.setString(5, blankToNull(reference));
                    payment.setLong(6, userId);
                    payment.executeUpdate();
                }
                try (PreparedStatement update = connection.prepareStatement(updateSql)) {
                    update.setBigDecimal(1, newPaid);
                    update.setString(2, newPaid.compareTo(total) == 0 ? "PAID" : "PARTIALLY_PAID");
                    update.setString(3, method);
                    update.setLong(4, billId);
                    update.executeUpdate();
                }
                connection.commit();
                return receipt;
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public List<PaymentRow> findPayments(long billId) throws SQLException {
        String sql = """
                SELECT receipt_number, amount, payment_method, reference_number, paid_at
                FROM payments
                WHERE bill_id=? AND payment_status='COMPLETED'
                ORDER BY paid_at DESC
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, billId);
            try (ResultSet result = statement.executeQuery()) {
                List<PaymentRow> payments = new ArrayList<>();
                while (result.next()) {
                    payments.add(new PaymentRow(result.getString("receipt_number"),
                            result.getBigDecimal("amount"), result.getString("payment_method"),
                            result.getString("reference_number"),
                            result.getTimestamp("paid_at").toLocalDateTime()));
                }
                return payments;
            }
        }
    }

    public void cancelUnpaidInvoice(long billId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                "UPDATE bills SET payment_status='VOID' WHERE bill_id=? AND"
                                        + " amount_paid=0 AND payment_status='UNPAID'")) {
            statement.setLong(1, billId);
            if (statement.executeUpdate() != 1)
                throw new SQLException("Only an unpaid invoice can be cancelled.");
        }
    }

    public BillingSummary summary() throws SQLException {
        String sql =
                """
                SELECT COALESCE(SUM(CASE WHEN payment_status IN ('UNPAID','PARTIALLY_PAID') THEN total_amount-amount_paid ELSE 0 END),0),
                       COALESCE((SELECT SUM(amount) FROM payments WHERE payment_status='COMPLETED' AND DATE(paid_at)=CURRENT_DATE),0),
                       SUM(CASE WHEN DATE(issued_at)=CURRENT_DATE THEN 1 ELSE 0 END) FROM bills
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)) {
            result.next();
            return new BillingSummary(
                    result.getBigDecimal(1), result.getBigDecimal(2), result.getLong(3));
        }
    }

    private String nextBillNumber(Connection c) throws SQLException {
        return nextNumber(c, "bills", "bill_number", "INV-");
    }

    private String nextReceiptNumber(Connection c) throws SQLException {
        return nextNumber(c, "payments", "receipt_number", "RCT-");
    }

    private String nextNumber(Connection c, String table, String column, String prefix)
            throws SQLException {
        String sql =
                "SELECT COALESCE(MAX(CAST(SUBSTRING_INDEX("
                        + column
                        + ",'-',-1) AS UNSIGNED)),0)+1 FROM "
                        + table;
        try (Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            r.next();
            return prefix + LocalDate.now().getYear() + "-" + String.format("%04d", r.getLong(1));
        }
    }

    private Bill map(ResultSet r) throws SQLException {
        return new Bill(
                r.getLong("bill_id"),
                r.getString("bill_number"),
                r.getLong("appointment_id"),
                r.getString("appointment_number"),
                r.getString("patient_number"),
                r.getString("patient_name"),
                r.getBigDecimal("consultation_fee"),
                r.getBigDecimal("treatment_subtotal"),
                r.getBigDecimal("discount_amount"),
                r.getBigDecimal("total_amount"),
                r.getBigDecimal("amount_paid"),
                r.getString("payment_status"),
                r.getString("latest_receipt"),
                r.getTimestamp("issued_at").toLocalDateTime());
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
