package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.BillingDao;
import sunrise.dental.clinic.dao.BillingDao.BillableAppointment;
import sunrise.dental.clinic.dao.BillingDao.BillingSummary;
import sunrise.dental.clinic.dao.BillingDao.PaymentRow;
import sunrise.dental.clinic.model.Bill;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;
import java.util.Set;

/** Validates monetary values and coordinates invoice and payment transactions. */
public final class BillingService {

    private static final Set<String> STATUSES = Set.of("UNPAID", "PARTIALLY_PAID", "PAID", "VOID");
    private static final Set<String> METHODS = Set.of("CASH", "CARD", "BANK_TRANSFER", "OTHER");
    private final BillingDao billingDao = new BillingDao();

    public List<Bill> findBills(String search, String status) throws SQLException {
        String clean = status == null ? "" : status.trim().toUpperCase().replace(' ', '_');
        if ("CANCELLED".equals(clean)) clean = "VOID";
        if (!clean.isEmpty() && !STATUSES.contains(clean))
            throw new IllegalArgumentException("Unknown invoice status.");
        return billingDao.findBills(search, clean);
    }

    public List<BillableAppointment> getUnbilledAppointments() throws SQLException {
        return billingDao.findUnbilledAppointments();
    }

    public BillingSummary getSummary() throws SQLException {
        return billingDao.summary();
    }

    public Bill createInvoice(
            BillableAppointment appointment,
            BigDecimal treatment,
            BigDecimal consultation,
            BigDecimal discount)
            throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist", "Cashier");
        if (appointment == null) throw new IllegalArgumentException("Select an appointment.");
        treatment = money(treatment, "Treatment charge");
        consultation = money(consultation, "Consultation fee");
        discount = money(discount, "Discount");
        BigDecimal subtotal = treatment.add(consultation);
        if (discount.compareTo(subtotal) > 0)
            throw new IllegalArgumentException("Discount cannot exceed the invoice subtotal.");
        if (subtotal.subtract(discount).compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Invoice total must be greater than zero.");
        Bill bill =
                billingDao.createInvoice(
                        appointment,
                        treatment,
                        consultation,
                        discount,
                        SessionContext.requireUserId());
        AuditService.getInstance()
                .record(
                        "CREATE",
                        "INVOICE",
                        bill.billNumber(),
                        "Created invoice for " + bill.patientName());
        return bill;
    }

    public String recordPayment(Bill bill, BigDecimal amount, String method, String reference)
            throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist", "Cashier");
        if (bill == null) throw new IllegalArgumentException("Select an invoice.");
        amount = money(amount, "Payment amount");
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        String cleanMethod = method == null ? "" : method.trim().toUpperCase().replace(' ', '_');
        if (!METHODS.contains(cleanMethod))
            throw new IllegalArgumentException("Select a valid payment method.");
        if (Set.of("CARD", "BANK_TRANSFER").contains(cleanMethod)
                && (reference == null || reference.isBlank()))
            throw new IllegalArgumentException(
                    "A transaction reference is required for card or bank payments.");
        String receipt =
                billingDao.recordPayment(
                        bill.id(), amount, cleanMethod, reference, SessionContext.requireUserId());
        AuditService.getInstance()
                .record(
                        "PAYMENT",
                        "INVOICE",
                        bill.billNumber(),
                        "Recorded payment " + receipt + " for LKR " + amount.toPlainString());
        return receipt;
    }

    public void cancelInvoice(Bill bill) throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist", "Cashier");
        if (bill == null) throw new IllegalArgumentException("Select an invoice.");
        billingDao.cancelUnpaidInvoice(bill.id());
        AuditService.getInstance()
                .record(
                        "VOID",
                        "INVOICE",
                        bill.billNumber(),
                        "Voided unpaid invoice for " + bill.patientName());
    }

    public List<PaymentRow> getPaymentHistory(Bill bill) throws SQLException {
        AccessControl.requireRole("Administrator", "Receptionist", "Cashier");
        if (bill == null) throw new IllegalArgumentException("Select an invoice.");
        return billingDao.findPayments(bill.id());
    }

    private BigDecimal money(BigDecimal value, String field) {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException(field + " cannot be negative.");
        if (value.scale() > 2) value = value.setScale(2, RoundingMode.HALF_UP);
        return value;
    }
}
